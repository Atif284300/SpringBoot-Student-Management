package com.practice.practice.Services;

import com.practice.practice.Identity.Students;
import com.practice.practice.Repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;


@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private StudentRepo studentRepo;

    @Override
    public UserDetails loadUserByUsername(String id) throws UsernameNotFoundException {
        int idd=Integer.parseInt(id);
        Students student = studentRepo.findById(idd).orElse(null);

        if(student==null){
            throw new UsernameNotFoundException("User not found");
        }

        return User.builder()
                .username(String.valueOf(student.getId()))
                .password(student.getPassword())
                .roles(student.getRole())
                .build();
    }
}
