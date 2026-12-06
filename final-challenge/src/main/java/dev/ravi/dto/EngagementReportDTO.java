package dev.ravi.dto;

public class EngagementReportDTO {
    private Long courseId;
    private String courseName;
    private int totalStudents;
    private Long agesSum;
    private int recentEnrollments;

    public EngagementReportDTO(
        Long courseId,
        String courseName
    ) {
        this.courseId = courseId;
        this.courseName = courseName;
        totalStudents = 0;
        agesSum = 0L;
        recentEnrollments = 0;
    }

    public Long getCourseId() {
        return courseId;
    }
    public String getCourseName() {
        return courseName;
    }
    public int getTotalStudents() {
        return totalStudents;
    }
    public void increaseTotalStudents() {
        this.totalStudents++;
    }
    public Long getAgesSum() {
        return agesSum;
    }
    public void addAgesSum(Long age) {
        this.agesSum += age;
    }
    public int getRecentEnrollments() {
        return recentEnrollments;
    }
    public void increaseRecentEnrollments() {
        this.recentEnrollments++;
    }
}
