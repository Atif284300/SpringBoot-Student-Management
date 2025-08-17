package com.practice.practice.Controller;

import com.practice.practice.Identity.Students;
import com.practice.practice.Services.StudentServicesImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class adminController {

    @Autowired
    private StudentServicesImpl studentServices;

    @PostMapping
    public ResponseEntity<?> addNewStudent(@RequestBody Students student){
        List<Students> studentInDb = studentServices.getStudentByPhNo(student.getPhoneNumber());
        if(!studentInDb.isEmpty()){
            for(Students s: studentInDb){
                if(s.getFirstName().equals(student.getFirstName()) && s.getLastName().equals(student.getLastName())){
                    return new ResponseEntity<>("User Already Exists", HttpStatus.CONFLICT);
                }
            }
        }
        studentServices.saveStudent(student);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }
    @PutMapping("/reset-pass/{id}")
    public ResponseEntity<?> resetPass(@PathVariable int id){
        Students student=studentServices.getStudentById(id);
        if(student==null)return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        studentServices.resetPassword(id,student,"");
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?> getAll(){
        List<Students> all=studentServices.getAll();
        if(!all.isEmpty() && all!=null){
            return new ResponseEntity<>(all,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("{id}")
    public ResponseEntity<?> getStudent(@PathVariable int id){
        Students student=studentServices.getStudentById(id);
        if(student==null)return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(student,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable int id){
        Students student = studentServices.getStudentById(id);
        if(student==null)return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        studentServices.deleteStudent(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody Students student){
        Students studentInDb = studentServices.getStudentById(student.getId());
        if(studentInDb!=null &&  studentInDb.getPassword().equals(student.getPassword())){
            studentServices.updateStudent(student.getId(), student);
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>("Invalid Pass or Id",HttpStatus.NOT_FOUND);
    }

}
