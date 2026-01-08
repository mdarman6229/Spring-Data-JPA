package com.app.raghu.Controller;

import java.security.Provider.Service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.app.raghu.Entity.Employee;
import com.app.raghu.Exception.EmployeeNotFoundException;
import com.app.raghu.Service.IEmployeeService;

@Controller
@RequestMapping("/v1/api/employee")
public class EmployeeController {
	
	@Autowired
	private IEmployeeService service;
	

	/***
	 * 1.SHOW REGISTER PAGE
	 * this method is used to display register page
	 * when end-user enter/ register with Get Type
	 */
	
	@GetMapping("/register")
	public String showRegPage() {
		return"EmployeeRegister";
	}
	
	/***
	 * 2.On click form submit, Read data(@ModelAttribute)
	 * This method is used to read from data as Model Attribute
	 * It will make call to service method by passing same form object
	 */
	@PostMapping("/save")
	public String saveFormData(
			@ModelAttribute Employee employee,
			Model model
			) 
	{
		Integer id=service.saveEmployee(employee);
		String message=new StringBuffer().append("' EMPLOYEE  ").
				append(id).append(" CREATED ' ").toString();
		model.addAttribute("message", message);
		
		return"EmployeeRegister";
		
	}
	
	
	/***
	 * 3.Display all rows as table
	 * This method is executed for request URL/ all+Get.
	 * it will fetch data from service as List<T>
	 * Send this data to UI(View) using Model(I)
	 * In UI use th:each="ob:${list}" to read data 
	 * and print HTML table
	 */
	@GetMapping("/all")
	public String showData(
			Model model,
			@RequestParam(value="message",required=false) String message
			) {
		List<Employee> list=service.getAllEmployee();
		model.addAttribute("list",list);
		model.addAttribute("message",message);
		
		return "EmployeeData";
	}
	/***
	 * 4.Delete message  based on id
	 * on click on hyperlink, a request made by browser look like
	 *  /employee/delete?id=someVal
	 *  Read data using Annotation @ReaquestParam and call service to delete from db.
	 * 
	 * 
	 */

	@GetMapping("/delete")
	public String deleteData(
			@RequestParam("id")Integer empId,
			RedirectAttributes attribute
			) 
	{
		String msg=null;
		try {
			service.deleteEmployee(empId);
			msg="Employee '" +empId+ "'Deleted";
		} catch (EmployeeNotFoundException e) {
			e.printStackTrace();
			msg=e.getMessage();
			
		}
		
//		String msg="Employee '" +empId+ "'Deleted";
		attribute.addAttribute("message",msg);
		return "redirect:/v1/api/employee/all";
	}

	
//	5.On click edit Link(Hyper link) show data in edit form
	@GetMapping("/edit")
	public String showEdit(
			@RequestParam("id") Integer empId,
			Model model,
			RedirectAttributes attributes
			)
	{
		String page=null;
		try {
			
			Employee employee=service.getOneEmployee(empId);
			model.addAttribute("employee",employee);
			page="EmployeeEdit";
		} catch (EmployeeNotFoundException e) {
			e.printStackTrace();
			attributes.addAttribute("message",e.getMessage());
			
			page = "redirect:all";
		}
		return page;
	}
	
//	6.update form data and submit
	@PostMapping("/update")
	public String updateData(
			@ModelAttribute Employee employee,
			RedirectAttributes attributes
			) 
	{
		service.UpdateEmployee(employee);
		attributes.addAttribute("message ","Employee '"+employee.getEmpId()+"' Updated !");
		return "redirect:all";
	}

}
