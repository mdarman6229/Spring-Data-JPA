package com.app.raghu.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.app.raghu.Entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
