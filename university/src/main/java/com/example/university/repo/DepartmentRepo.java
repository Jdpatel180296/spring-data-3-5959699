package com.example.university.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.university.domain.Department;

public interface DepartmentRepo extends JpaRepository<Department, Integer> {

  // findByName
  Optional<Department> findByName(String name);
}
