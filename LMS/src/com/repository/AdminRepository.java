package com.repository;

import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.utility.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminRepository {

    public List<CourseDto> getCourseInfo() {
        List<CourseDto> list = new ArrayList<>();
        try(Connection con = DBConnection.dbConnect()){
            String sql = """
                    select c.id as course_id,
                    c.name as course_name,
                    c.fee,
                    i.name as instructor_name,
                    d.name as department_name
                    from course c
                    JOIN instructor i ON c.instructor_id = i.id
                    JOIN department d ON c.department_id = d.id
                    """;
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rst = stmt.executeQuery();
            while(rst.next()){
                CourseDto dto = new CourseDto(
                        rst.getInt("course_id"),
                        rst.getString("course_name"),
                        rst.getDouble("fee"),
                        rst.getString("instructor_name"),
                        rst.getString("department_name")
                );
                list.add(dto);
            }
        }
        catch(SQLException e){
            System.out.println("Operation denied");
            // e.printStackTrace();
        }
        return list;
    }

    public List<LearnerDto> getLearnerInfo() {
        List<LearnerDto> list = new ArrayList<>();

        try(Connection con = DBConnection.dbConnect()){
            String sql= """
                    select l.id as id,
                    l.name as name,
                    u.username as username,
                    c.mail1 as email,
                    coalesce(a.city , 'Not Provided') as city
                    from learner l
                    LEFT JOIN user u ON l.user_id = u.id
                    LEFT JOIN contact c ON l.contact_id = c.id
                    LEFT JOIN adress a ON l.adress_id = a.id;
                    """;
            PreparedStatement stmt = con.prepareCall(sql);
            ResultSet rst =  stmt.executeQuery();
            while(rst.next()){
                LearnerDto dto = new LearnerDto(
                        rst.getInt("id"),
                        rst.getString("name"),
                        rst.getString("username"),
                        rst.getString("email"),
                        rst.getString("city")
                );
                list.add(dto);
            }
        }
        catch(SQLException e){
            System.out.println("Operation denied");
            e.printStackTrace();

        }
        return list;
    }

    public List<InstructorDto> getInstructorInfo() {
        List<InstructorDto> res = new ArrayList<>();
        try(Connection con = DBConnection.dbConnect()){
            String sql= """
                    Select i.id , i.name , u.username , c.mail1, coalesce(a.city , 'Not Provided') as city, i.salary , cc.name as course_name
                    from instructor i
                    left join user u on i.user_id= u.id
                    left join contact c on i.contact_id = c.id
                    left join adress a on i.adress_id = a.id
                    left join course cc on  cc.instructor_id = i.id;
                    """;
            PreparedStatement stmt = con.prepareCall(sql);
            ResultSet rst =  stmt.executeQuery();
            while(rst.next()){
                InstructorDto dto = new InstructorDto(
                        rst.getInt("id"),
                        rst.getString("name"),
                        rst.getString("username"),
                        rst.getString("mail1"),
                        rst.getString("city"),
                        rst.getDouble("salary"),
                        rst.getString("course_name")
                );
                res.add(dto);
            }
        }
        catch(SQLException e){
            System.out.println("Operation denied");
            e.printStackTrace();

        }
        return res;
    }
    // enrolls instructor via admin
    public int instructorSignUp(
            String name,
            String username,
            String password,
            double salary,
            String phone,
            String email,
            String city,
            String state,
            String pincode) {

        int instructorId = 0;

        try (Connection con = DBConnection.dbConnect();
             CallableStatement cstmt = con.prepareCall("{CALL instructor_signup(?,?,?,?,?,?,?,?,?,?)}")) {

            cstmt.setString(1, name);
            cstmt.setString(2, username);
            cstmt.setString(3, password);
            cstmt.setDouble(4, salary);
            cstmt.setString(5, phone);
            cstmt.setString(6, email);
            cstmt.setString(7, city);
            cstmt.setString(8, state);
            cstmt.setString(9, pincode);

            cstmt.registerOutParameter(10,Types.INTEGER);

            cstmt.execute();

            instructorId = cstmt.getInt(10);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return instructorId;
    }
}