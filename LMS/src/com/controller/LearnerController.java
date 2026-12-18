
package com.controller;

import com.dao.LearnerDao;
import com.dao.impl.LearnerDaoImpl;
import com.dto.CourseDto;
import com.dto.EnrolledCourseDto;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class LearnerController {

    Scanner sc = new Scanner(System.in);
    LearnerDao learnerDao = new LearnerDaoImpl();

    public void process(long learnerId) {

        while (true) {
            IO.println("--------------Learner Dashboard-----------");
            IO.println("1 to see all enrolled courses");
            IO.println("2 to enroll in a course");
            IO.println("3 View Courses by Instructor");
            IO.println("4 update Learner Profile");
            IO.println("5 Delete Learner Profile");
            IO.println("0 Exit");
            IO.println("------------------------------------------");

            int input = Integer.parseInt(sc.nextLine().trim());

            if (input == 0) break;

            switch (input) {

                case 1 -> {
                    List<EnrolledCourseDto> list =
                            learnerDao.getEnrolledCourses(learnerId);

                    if (list.isEmpty()) {
                        IO.println("You have not enrolled in any courses yet.");
                    } else {
                        IO.println("----------YOUR ENROLLED COURSES----------");
                        list.forEach(System.out::println);
                    }
                }

                case 2 -> {
                    Map<String, List<CourseDto>> map =
                            learnerDao.viewCoursesByInstructorV1();

                    for (String key : map.keySet()) {
                        IO.println("Instructor: " + key.toUpperCase());
                        map.get(key).forEach(System.out::println);
                    }

                    IO.println("Enter course ID to enroll:");
                    int courseId = sc.nextInt();

                    learnerDao.enrollCourse(learnerId, courseId);
                }

                case 3 -> {
                    Map<String, List<CourseDto>> map =
                            learnerDao.viewCoursesByInstructorV1();

                    for (String key : map.keySet()) {
                        IO.println("Instructor: " + key.toUpperCase());
                        map.get(key).forEach(System.out::println);
                    }
                }
                case 4 ->{
                    IO.println("Enter Secondary Phone to update :");
                    String phone = sc.nextLine();
                    IO.println("Enter Secondary mail to update :");
                    String mail = sc.nextLine();
                    learnerDao.updateInfo(learnerId,phone,mail);

                }
                case 5->{
                    IO.println("Are you Sure you want to delete your Account (  Press 1 to delete 0 to cancel):");
                    int n = sc.nextInt();
                    if(n==1){
                        learnerDao.deleteUser(learnerId);
                        break;
                    }
                    else {
                        IO.println("operation cancelled");
                    }

                }

                default -> IO.println("Invalid input");
            }
        }
    }
}
