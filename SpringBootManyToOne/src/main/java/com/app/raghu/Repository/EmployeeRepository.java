package com.app.raghu.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.app.raghu.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	
	@Query("SELECT emp.empName,dept.deptName FROM Employee emp Inner Join emp.db as dept")
//	@Query("SELECT e.empName, d.deptName FROM Employee e INNER JOIN e.db d")
	List<Object[]> getEnameDeptNames();
	
	@Query("SELECT emp.empName,dept.deptName FROM Employee emp LEFT OUTER JOIN emp.db as dept")
	List<Object[]> getAllDeptsAndEnamesIfExist();
	
	@Query("SELECT emp.empName,dept.deptName FROM Employee emp RIGHT OUTER JOIN emp.db as dept")
	List<Object[]> getAllEnameAndDeptsIfExist();
	

}
