
package com.dao.impl;

import com.dao.LearnerDao;
import com.dto.CourseDto;
import com.dto.EnrolledCourseDto;
import com.repository.AdminRepository;
import com.repository.LearnerRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LearnerDaoImpl implements LearnerDao {

    AdminRepository adminRepository = new AdminRepository();
    LearnerRepository learnerRepository = new LearnerRepository();

    @Override
    public Map<String, List<CourseDto>> viewCoursesByInstructorV1() {
        List<CourseDto> listCourses = adminRepository.getCourseInfo();

        return listCourses.stream()
                .collect(Collectors.groupingBy(CourseDto::instructorName));
    }

    @Override
    public List<EnrolledCourseDto> getEnrolledCourses(long learnerId) {
        return learnerRepository.getEnrolledCourses(learnerId);
    }
    @Override
    public void enrollCourse(long learnerId, int courseId) {
        learnerRepository.enrollCourse(learnerId, courseId);
    }

    @Override
    public void updateInfo(long learnerId, String phone, String email) {
        learnerRepository.updateContact(learnerId,phone,email);
    }

    @Override
    public void deleteUser(long learnerId) {
   learnerRepository.deleteUser(learnerId);
    }
}
