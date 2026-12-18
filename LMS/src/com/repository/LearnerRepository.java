
package com.repository;

import com.dto.EnrolledCourseDto;
import com.utility.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LearnerRepository {

    public List<EnrolledCourseDto> getEnrolledCourses(long learnerId) {

        List<EnrolledCourseDto> list = new ArrayList<>();

        String sql = """
                SELECT c.id AS course_id,
                       c.name AS course_name,
                       c.fee,
                       i.name AS instructor_name,
                       d.name AS department_name,
                       lc.date_of_enrollment,
                       lc.amount_paid,
                       lc.coupon,
                       lc.discount
                FROM learner_course lc
                JOIN course c ON lc.course_id = c.id
                JOIN instructor i ON c.instructor_id = i.id
                JOIN department d ON c.department_id = d.id
                WHERE lc.learner_id = ?
                ORDER BY lc.date_of_enrollment DESC
                """;

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setLong(1, learnerId);

            try (ResultSet rst = stmt.executeQuery()) {
                while (rst.next()) {

                    EnrolledCourseDto dto = new EnrolledCourseDto(
                            rst.getInt("course_id"),
                            rst.getString("course_name"),
                            rst.getDouble("fee"),
                            rst.getString("instructor_name"),
                            rst.getString("department_name"),
                            rst.getDate("date_of_enrollment").toLocalDate(),
                            rst.getDouble("amount_paid"),
                            rst.getString("coupon"),
                            rst.getInt("discount")
                    );

                    list.add(dto);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    public void enrollCourse(long learnerId, int courseId) {

        try (Connection con = DBConnection.dbConnect()) {

            String sql = "{CALL enroll_course(?,?)}";

            CallableStatement cstmt = con.prepareCall(sql);

            cstmt.setLong(1, learnerId);
            cstmt.setInt(2, courseId);

            cstmt.execute();

            System.out.println("Successfully enrolled in the course!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public void updateContact(long learnerId ,String phone , String email){
        try(Connection con = DBConnection.dbConnect()){
            String sql= """
                    Update contact c
                    JOIN learner l on l.contact_id = c.id
                    SET c.ph2 = ?,c.mail2=?
                    where l.id = ?
                    """;
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,phone);
            ps.setString(2,email);
            ps.setLong(3,learnerId);
            ps.executeUpdate();
            IO.println("updation successfull");
        }
        catch (SQLException e){
           IO.println("Error occured whileupdation");
        }
    }
    public void deleteUser(long learnerId){
        try(Connection con  = DBConnection.dbConnect()){
            String sql = """
                    Delete u from user u
                    join learner l on l.user_id = u.id
                    where l.id = ?
                    """;
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setLong(1,learnerId);
            ps.executeUpdate();
            IO.println("user Deleted successfully");

    }
        catch (SQLException e){
            IO.println("user Deletion failed");
        }
    }
}
