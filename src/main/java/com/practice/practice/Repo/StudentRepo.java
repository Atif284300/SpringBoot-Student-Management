package com.practice.practice.Repo;

import com.practice.practice.Identity.Students;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepo extends JpaRepository<Students,Integer> {
     List<Students> findByphoneNumber(long phNo);
}
