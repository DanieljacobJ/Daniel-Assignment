
package com.repository;

import com.dto.CourseDto;
import com.utility.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InstructorRepository {

    public List<CourseDto> getAssignedCourses(long instructorId) {

        List<CourseDto> courses = new ArrayList<>();

        String sql = """
                SELECT c.id, c.name, c.fee,
                       i.name AS instructor_name,
                       d.name AS department_name
                FROM course c
                JOIN instructor i ON c.instructor_id = i.id
                JOIN department d ON c.department_id = d.id
                WHERE c.instructor_id = ?
                """;

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setLong(1, instructorId);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                courses.add(new CourseDto(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("fee"),
                        rs.getString("instructor_name"),
                        rs.getString("department_name")
                ));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return courses;
    }
    public void updateContactInfo(long instructorId, String phone , String mail){
        try (Connection con = DBConnection.dbConnect()){
            String sql = "{call InstructorContactUpdate(?,?,?)}";
            CallableStatement callableStatement = con.prepareCall(sql);
            callableStatement.setLong(1,instructorId);
            callableStatement.setString(2,phone);
            callableStatement.setString(3,mail);
            callableStatement.execute();
            IO.println("Updation Successfull");
        }
        catch (SQLException e){
            IO.println("Updation Failed");
        }
    }
}
