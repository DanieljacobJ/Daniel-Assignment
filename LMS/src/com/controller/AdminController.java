package com.controller;

import com.dao.AdminDao;
import com.dao.ProductDao;
import com.dao.impl.AdminDaoImpl;
import com.dao.impl.ProductDaoImpl;
import com.dto.CategoryDto;
import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;

import java.util.List;
import java.util.Scanner;

public class AdminController {

    Scanner sc = new Scanner(System.in);
    AdminDao adminDao = new AdminDaoImpl();
    ProductDao productDao = new ProductDaoImpl();
    public void displayMenu(){
        IO.println("----------ADMIN------------");
        IO.println("1 to onboard instructor"); //-- u guys do it
        IO.println("2 to view course info");
        IO.println("3 to view learner info");
        IO.println("4 to view instructor info");
        IO.println("5 to view course info for specific department");
        IO.println("6 to view course info with sorting options");
        IO.println("7 to view no of products per Category");
        IO.println("0 to Exit");
        IO.println("---------------------------");
    }

    public List<CourseDto> getCoursesInfo() {
        return adminDao.getCourseInfo();
    }
    public List<LearnerDto> getLearnerInfo() {
        return adminDao.getLearnerInfo();
    }
    public List<InstructorDto> getInstructorDto(){
        return  adminDao.getInstructorInfo();
    }
    public List<CourseDto> getCourseInfoByDepartment() {return adminDao.getCourseInfoByDepartment();}
    public List<CourseDto> getCourseInfoWithSorting() {
        return adminDao.getCourseInfoWithSorting();
    }
    public List<CategoryDto> getNoOfProducts(){ return productDao.getCategoryWiseCount();}
    public void instructorSignUp() {
        IO.println("Enter instructor name:");
        String name = sc.nextLine();

        IO.println("Enter username:");
        String username = sc.nextLine();

        IO.println("Enter password:");
        String password = sc.nextLine();

        IO.println("Enter salary:");
        double salary = sc.nextDouble();
        sc.nextLine();

        IO.println("Enter phone number:");
        String phone = sc.nextLine();

        IO.println("Enter email:");
        String email = sc.nextLine();

        IO.println("Enter city:");
        String city = sc.nextLine();

        IO.println("Enter state:");
        String state = sc.nextLine();

        IO.println("Enter pincode:");
        String pincode = sc.nextLine();

        int instructorId = adminDao.instructorSignUp(
                name, username, password, salary,
                phone, email, city, state, pincode
        );

        if (instructorId > 0) {
            IO.println("Instructor onboarded successfully!");
            IO.println("Instructor ID: " + instructorId);
        }
    }
}