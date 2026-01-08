package com.app.raghu.Service.imp;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.raghu.Entity.Employee;
import com.app.raghu.Exception.EmployeeNotFoundException;
import com.app.raghu.Repository.EmployeeRepository;
import com.app.raghu.Service.IEmployeeService;

@Service
public class EmployeeServiceImpl implements IEmployeeService {
	@Autowired
	private final EmployeeRepository repo;

    
    public EmployeeServiceImpl(EmployeeRepository repo) {
        this.repo = repo;
    }

   
    public Integer saveEmployee(Employee e) {
    	Double hra=e.getEmpSal()*(12.0/100);
    	Double ta=e.getEmpSal()*(4.0/100);
    	e.setEmpHra(hra);
    	e.setEmpTa(ta);
        e = repo.save(e);
        return e.getEmpId();
    }

    
    public void UpdateEmployee(Employee e) {
    	Double hra=e.getEmpSal()*(12.0/100);
    	Double ta=e.getEmpSal()*(4.0/100);
    	e.setEmpHra(hra);
    	e.setEmpTa(ta);
        repo.save(e);
    }
     
   
    
    public void deleteEmployee(Integer id) {
//        repo.deleteById(id);
//    	Optional<Employee> opt=repo.findById(id);
//    	if(opt.isPresent()) {
//    		repo.delete(opt.get());
//    	}else {
//    		throw new EmployeeNotFoundException("Employee '"+id+"'Not Found");
//    	}
    
    	
    	repo.delete(
    	        repo.findById(id)
    	            .orElseThrow(() -> 
    	            new EmployeeNotFoundException("Employee '" + id + "' Not Found")));
    
//
    }
    	

    			

    public Employee getOneEmployee(Integer id)throws EmployeeNotFoundException {
    	
    	
        return repo.findById(id)
                   .orElseThrow(() -> new EmployeeNotFoundException("Employee '"+id+"' not found"));
    }

    public List<Employee> getAllEmployee() {
        List<Employee> list= repo.findAll();
        return list;
    }
}