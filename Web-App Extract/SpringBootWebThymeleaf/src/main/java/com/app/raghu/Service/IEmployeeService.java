package com.app.raghu.Service;

import java.util.List;

import com.app.raghu.Entity.Employee;
import com.app.raghu.Exception.EmployeeNotFoundException;

public interface IEmployeeService {
	
	Integer saveEmployee(Employee e);
	void UpdateEmployee(Employee e);
	void deleteEmployee(Integer id);
	Employee getOneEmployee(Integer id);
	List<Employee> getAllEmployee();

}
