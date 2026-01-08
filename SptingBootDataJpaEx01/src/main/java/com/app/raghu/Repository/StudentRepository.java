package com.app.raghu.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.raghu.Entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{

}
