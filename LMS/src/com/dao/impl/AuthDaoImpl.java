package com.dao.impl;

import com.dao.AuthDao;
import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.model.Learner;
import com.repository.AuthRepository;

import java.sql.SQLException;

public class AuthDaoImpl implements AuthDao {
    AuthRepository authRepository = new AuthRepository();
    @Override
    public Role login(String username, String password) throws InvalidCredentialsException {
        Role role = authRepository.login(username,password);
        return role;
    }

    @Override
    public void signUp(Learner learner) {
        try {
            authRepository.signUp(learner);
        } catch (SQLException e) {
            IO.println("Problem in signing up, contact admin");
        }

    }
    @Override
    public long getLearnerId(String username) {
        return authRepository.getLearnerId(username);
    }

    @Override
    public long getInstructorId(String username) {
        return authRepository.getInstructorId(username);
    }
}
