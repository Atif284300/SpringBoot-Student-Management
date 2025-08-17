package com.practice.practice.Services;

import com.practice.practice.Identity.Students;

import java.util.List;

public interface StudentServices {
     void deleteStudent(int id);

     Students saveStudent(Students student);

     Students getStudentById(int id);

     List<Students> getAll();
     List<Students> getStudentByPhNo(long phNo);
     Students updateStudent(int id, Students updatedStudent);
     void resetPassword(int id,Students student,String newPass);


}
