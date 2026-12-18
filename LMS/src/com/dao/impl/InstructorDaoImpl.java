package com.dao.impl;

import com.dao.InstructorDao;
import com.dto.CourseDto;
import com.repository.InstructorRepository;

import java.util.List;

public class InstructorDaoImpl implements InstructorDao {
    InstructorRepository instructorRepository = new InstructorRepository();
    @Override
    public List<CourseDto> getCourses(long instructorId) {
        return instructorRepository.getAssignedCourses(instructorId);
    }

    @Override
    public void updateSecondaryContact(long instructorId , String phone , String mail) {
        instructorRepository.updateContactInfo(instructorId,phone, mail);
    }
}
