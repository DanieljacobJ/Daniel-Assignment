package com.dao;

import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;

import java.util.List;

public interface AdminDao {
    List<CourseDto> getCourseInfo();

    List<LearnerDto> getLearnerInfo();

    List<InstructorDto> getInstructorInfo();
    List<CourseDto> getCourseInfoByDepartment();
    List<CourseDto> getCourseInfoWithSorting();
    int instructorSignUp(
            String name,
            String username,
            String password,
            double salary,
            String phone,
            String email,
            String city,
            String state,
            String pincode
    );
}
