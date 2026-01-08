package com.app.raghu.rest;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.app.raghu.entity.Role;
import com.app.raghu.entity.User;



@RestController
@RequestMapping("/user")
public class UserRestController {
	
	@GetMapping("/one")
//	@ResponseBody
	public ResponseEntity<User> getOneObj(){
		
		User ob=new User(101,"ABC","Dev","Mdarman786",
				Set.of("p1","p2"),
				Map.of("M1","AA","M2","AB")
				);
		ResponseEntity<User> response=new ResponseEntity<>(ob,HttpStatus.OK);
		return response;
	}
	
	@GetMapping("/list")
	public ResponseEntity<List<Role>> getAllRoles(){
		
		List<Role> role=Arrays.asList(
				new Role(101,"ADMIN"),
				new Role(102,"BA"),
				new Role(103,"QA")
				);
		
		ResponseEntity<List<Role>> response=new ResponseEntity<>(role,HttpStatus.OK);
		return response;
	}
	@GetMapping("/map")
	public ResponseEntity<Map<String,Role>> getMapRoles(){
		
		Map<String,Role> rolesMap=Map.of(
				
				"R1",new Role(10,"Arman"),
				"R2",new Role(11,"Murtuja"),
				"R3",new Role(12,"Sahil")
				);
		
		ResponseEntity<Map<String,Role>> response=new ResponseEntity<>(rolesMap,HttpStatus.OK);
		
		return response;
	}

}
