package com.practice.practice.Services;

import com.practice.practice.Identity.Students;
import com.practice.practice.Repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServicesImpl implements StudentServices{

    @Autowired
    private StudentRepo studentRepo;

    @Override
    public void deleteStudent(int id) {
        studentRepo.deleteById(id);
    }

    @Override
    public Students saveStudent(Students student) {
        return studentRepo.save(student);
    }

    @Override
    public Students getStudentById(int id) {
        return studentRepo.findById(id).orElse(null);
    }

    @Override
    public List<Students> getAll() {
        return studentRepo.findAll();
    }

    @Override
    public List<Students> getStudentByPhNo(long phNo){
        return studentRepo.findByphoneNumber(phNo);
    }

    @Override
    public Students updateStudent(int id, Students updatedStudent) {
        return studentRepo.findById(id)
                .map(existingStudent -> {
                    existingStudent.setFirstName(updatedStudent.getFirstName());
                    existingStudent.setLastName(updatedStudent.getLastName());
                    existingStudent.setPhoneNumber(updatedStudent.getPhoneNumber());
                    return studentRepo.save(existingStudent);
                })
                .orElse(null);
    }

    @Override
    public void resetPassword(int id,Students student,String newPass) {
        String pass;
        if(newPass.equals(""))pass="defaultPass";
        else{
            pass=newPass;
        }
        studentRepo.findById(id).map(existingStudent -> {
            existingStudent.setPassword(pass);
            return studentRepo.save(existingStudent);
        }).orElse(null);
    }
}