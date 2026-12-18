package com.dao.impl;

import com.dao.MySampleDao;
import com.enums.SortDirection;
import com.exception.InvalidInputException;
import com.exception.InvalidListException;
import com.model.Student;

import java.util.List;

// this is our service class that writes logic
public class MySampleDaoImpl implements MySampleDao {

    @Override
    public int sum(int x, int y) {
        return x+y;
    }
    @Override
    public String computeGrade(List<Double> list) {
        /* validation */
        if(list == null || list.isEmpty()){
            throw new InvalidListException("List cannot be null or empty");
        }

        if(list.size() <3 || list.size() > 7){
            throw new InvalidInputException("There shd be min 3 subject and max 7 subjects");
        }

        list.forEach(e-> {
            if(e>100 || e<0){
                throw new InvalidInputException("Marks of each subject shd be between 0-100");

            }
        }) ;

        /* functional logic */
        // compute no. of subjects
        int numSubjects = list.size();
        // compute total marks
        double totalMarks = list.size() * 100;
        // compute marks scored
        double marksScored =  list.stream().mapToDouble(e -> e).sum();
        // compute percent
        double percent  = (marksScored * 100) / totalMarks;
        // compute grade
        return  percent >= 75? "A" : percent > 65? "B" : "C";
    }
    @Override
    public List<String> getCityFromStudentList(List<Student> list) {

        if(list == null || list.isEmpty())
            throw new InvalidListException("List cannot be null or empty");

        return list.stream()
                .map(Student :: getCity)
                .distinct()
                .toList(); // List<String>
    }

    @Override
    public List<Student> sortStudentByAge(List<Student> list, SortDirection direction) {
        if(list.isEmpty()||list==null){
            throw new InvalidListException("List Cannot Be Null");
        }
        if(direction == SortDirection.ASC){
            return list.stream().sorted((s1,s2)->s1.getAge()-s2.getAge()).toList();
        }
        if(direction == SortDirection.DESC){
            return list.stream().sorted((s1,s2)->s2.getAge()-s1.getAge()).toList();
        }
        return List.of();
    }
    @Override
    public long countStudentsByCity(List<Student> list, String city) {
        if(list == null || list.isEmpty())
            throw new InvalidListException("List cannot be null or empty");

        if(city == null)
            throw new InvalidInputException("city cannot be null");

        return list.stream()
                .filter(s-> s.getCity().equals(city))
                .count();
    }
}
//expectation
//5+3:8
//4+4:8
//-2+6:4
//-2+-2:-4