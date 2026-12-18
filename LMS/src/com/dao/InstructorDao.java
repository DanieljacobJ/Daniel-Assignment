package com.dao;

import com.dto.CourseDto;

import java.util.List;

public interface InstructorDao {
    List<CourseDto> getCourses(long instructorId);
    void updateSecondaryContact(long instructorId, String phone , String mail);
}
