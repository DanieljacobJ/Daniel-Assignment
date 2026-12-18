package com.dao;

import com.dto.CourseDto;
import com.dto.EnrolledCourseDto;

import java.util.List;
import java.util.Map;

public interface LearnerDao {
    Map<String, List<CourseDto>> viewCoursesByInstructorV1();
    List<EnrolledCourseDto> getEnrolledCourses(long learnerId);
    void enrollCourse(long learnerId, int courseId);
    void updateInfo(long learnerId, String phone , String email);
    void deleteUser(long learnerId);
}