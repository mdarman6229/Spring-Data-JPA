package com.app.raghu.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.app.raghu.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
	
//	@Query(___)
//	Return type abstractMethod(<param>)
	
//	SQL: 1.fetch one column data
	
	@Query("select e.empName from Employee e")
	List<String> getAllEmpNames();
	
//	SQL:2. select All column
//	@Query("Select e From Employee e")
	@Query("from Employee e")
	List<Employee> fetchAllEmps();
	
//	SQL:3.select multiple column
	@Query("select e.empId,e.empName from Employee e")
	List<Object[]> fetchIdAndNames();
	
//	SQL:4.fetch one column and one row data.
	@Query("select e.empName From Employee e where e.empId=:id")
	Optional<String> getEmpNameById(Integer id);
	
//	SQL:5.All column and one row.
	@Query("select e from Employee e where empId=:id")
	Optional<Employee> fetchEmployeeById(Integer id);
	

}
