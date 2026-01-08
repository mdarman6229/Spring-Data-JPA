package com.app.raghu.repo;

import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.app.raghu.Entity.Student;

public interface StudentRepository extends CrudRepository<Student, Integer> {

	
	

}
