package com.controller;

import com.dao.InstructorDao;
import com.dao.impl.InstructorDaoImpl;
import com.dto.CourseDto;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InstructorController {
    Scanner sc = new Scanner(System.in);
    InstructorDao instructorDao = new InstructorDaoImpl();
    public void process(long instructorId){
        while (true) {
            IO.println("--------------Instructor Dashboard-----------");
            IO.println("1 to see Instructor courses");
            IO.println("2 to update secondary contact info");
            IO.println("0 Exit");
            IO.println("------------------------------------------");

            int input = Integer.parseInt(sc.nextLine().trim());

            if (input == 0) break;
            switch(input){
                case 1->{
                    List<CourseDto> list = instructorDao.getCourses(instructorId);
                    list.forEach(System.out::println);
                }
                case 2 ->{
                     IO.println("Enter Secondary Phone Number:");
                     String phone = sc.nextLine();
                    IO.println("Enter Secondary email:");
                    String mail = sc.nextLine();
                    instructorDao.updateSecondaryContact(instructorId,phone,mail);

                }
            }

    }
}
}
