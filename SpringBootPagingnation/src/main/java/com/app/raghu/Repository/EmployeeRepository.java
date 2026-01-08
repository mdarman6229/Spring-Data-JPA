package com.app.raghu.Repository;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.app.raghu.Entity.Employee;

public interface EmployeeRepository extends PagingAndSortingRepository<Employee, Integer> {
	

}
