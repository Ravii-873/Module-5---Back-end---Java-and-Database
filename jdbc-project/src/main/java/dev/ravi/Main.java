package dev.ravi;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/jdbc_database";
        String user = "postgres";
        String password = "root";

        try {
            Connection connection = DriverManager.getConnection(url, user, password);
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM employees WHERE LEFT(emp_name, 1) IN ('A', 'C', 'E')");

            System.out.println("id // name // job title // salary // hire date");
            while(resultSet.next()){
                String emp_id = resultSet.getString("emp_id");
                String emp_name = resultSet.getString("emp_name");
                String job_title = resultSet.getString("job_title");
                String salary = resultSet.getString("salary");
                String hire_date = resultSet.getString("hire_date");

                System.out.println(emp_id + " " + emp_name + " " + job_title + " " + salary + " " + hire_date);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}