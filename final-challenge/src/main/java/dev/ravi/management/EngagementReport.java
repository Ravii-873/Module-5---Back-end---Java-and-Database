package dev.ravi.management;

import dev.ravi.dto.EngagementReportDTO;
import dev.ravi.model.*;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.TreeMap;

public class EngagementReport {
    public static void generateReport(EntityManager em){
        List<Courses> coursesList = ManageCourses.coursesList(em);
        TreeMap<Long, EngagementReportDTO> coursesData = new TreeMap<>();

        for(Courses course : coursesList){
            EngagementReportDTO newCourseDataDTO = 
                    new EngagementReportDTO(course.getId(), course.getName());
            
            coursesData.put(course.getId(), newCourseDataDTO);
        }

        // Fetch raw enrollment data to perform grouping and exact age calculation 
        // in-memory (Java), avoiding SQL/JPQL date function imprecisions and 
        // relational grouping limitations, such as SQL inability to return
        // lists of students in columns.
        List<Enrollments> enrollmentsList = ManageEnrollments.enrollmentsList(em);
        

        LocalDate now = LocalDate.now();
        LocalDate thirtyDaysAgo = now.minusDays(30);

        for(Enrollments enrollment : enrollmentsList){
            Courses course = enrollment.getCourse();
            Long courseId = course.getId();

            Students student = enrollment.getStudent();
            Long studentAge = ChronoUnit.DAYS.between(student.getBirthdate(), LocalDate.now());

            boolean isRecent = !enrollment.getDate().isBefore(thirtyDaysAgo);
            
            if(coursesData.containsKey(courseId)){
                EngagementReportDTO courseDataDto = coursesData.get(courseId);
                courseDataDto.increaseTotalStudents();
                courseDataDto.addAgesSum(studentAge);
                if(isRecent)
                    courseDataDto.increaseRecentEnrollments();
            }
        }

        System.out.println("\n===== Relatório de engajamento =====\n");
        coursesData.forEach((courseId, cdDto) -> {
            double averageAgeDays;
            if(cdDto.getTotalStudents() != 0)
                averageAgeDays = cdDto.getAgesSum() / cdDto.getTotalStudents();
            else averageAgeDays = 0;
            double averageAgeYears = averageAgeDays / 365.25;
            
            System.out.println("  Curso: ");
            System.out.println("    ID ...................: " + cdDto.getCourseId());
            System.out.println("    Nome .................: " + cdDto.getCourseName());
            System.out.println("  Alunos: ");
            System.out.println("    Quantidade ...........: " + cdDto.getTotalStudents() + " aluno(s)");
            System.out.printf("    Idade média ..........: %.2f ano(s)\n", averageAgeYears);
            System.out.println("  Matrículas: ");
            System.out.println("    Nos últimos 30 dias ..: " + cdDto.getRecentEnrollments() + " matrícula(s)");
            System.out.println();
        });
    }
}
