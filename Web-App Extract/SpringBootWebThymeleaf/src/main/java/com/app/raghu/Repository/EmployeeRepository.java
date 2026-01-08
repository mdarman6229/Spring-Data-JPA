package com.app.raghu.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.raghu.Entity.Employee;

public interface EmployeeRepository 
            extends JpaRepository<Employee, Integer>
{

	
}
