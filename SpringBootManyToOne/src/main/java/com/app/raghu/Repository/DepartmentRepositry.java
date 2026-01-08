package com.app.raghu.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.raghu.entity.Department;

public interface DepartmentRepositry extends JpaRepository<Department, Integer> {

}
