package com.practice.practice.Controller;
import com.practice.practice.Identity.Students;
import com.practice.practice.Services.StudentServicesImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentServicesImpl studentServices;

    @GetMapping()
    public ResponseEntity<?> get(@RequestBody int id,@RequestBody String pass){
        Students studentInDb = studentServices.getStudentById(id);
        if(studentInDb==null || !studentInDb.getPassword().equals(pass))return new ResponseEntity<>(HttpStatus.NOT_FOUND);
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
    @PutMapping("/reset-pass/{id}/{oldPass}")
    public ResponseEntity<?> resetPass(@PathVariable int id,@RequestBody String newPass,@PathVariable String oldPass){
        Students student=studentServices.getStudentById(id);
        if(student!=null && student.getPassword().equals(oldPass)){
            studentServices.resetPassword(id,student,newPass);
            return new ResponseEntity<>("Pass Changed",HttpStatus.OK);
        }
        return new ResponseEntity<>("Wrong id or Pass",HttpStatus.OK);
    }
}
