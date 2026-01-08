package com.app.raghu.entity;

import java.util.Enumeration;
import java.util.Random;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/product")
public class ProductRestController {
	
//	Using Request Param
//	..Dataa?pid=10&pname=A
	@GetMapping("/dataa")
	public ResponseEntity<String> showDataA(
			@RequestParam("pid") Integer id,
			@RequestParam("pname") String name
			)
	{
		System.out.println(" PID "+id+" PNAME "+name);
		return new ResponseEntity<String>("CHECK AT CONSOLE ",HttpStatus.OK);
	}
	
//	Using Path Variable
//	...Data/10/A
	@GetMapping("/datab/{pid}/{pname}")
	public ResponseEntity<String> showDataB(
			@PathVariable("pid") Integer id,
			@PathVariable("pname") String name
			)
	{
		System.out.println("PID "+id+" PNAME "+name);
		
		return new ResponseEntity<String>("CHECT AT THE CONSOLE",HttpStatus.OK);
	}
	
	@PostMapping("details")
	public ResponseEntity<String> showHeaders(
			@RequestHeader("Content-type") String type,
			@RequestHeader("Content-Leng") String len,
			@RequestHeader("Authorization") String auth,
			
			HttpServletRequest req
			)
	{
		Enumeration<String> name=req.getHeaderNames();
		while(name.hasMoreElements()) {
			String hdr=name.nextElement();
				System.out.println(hdr+" "+req.getHeader(hdr));
			
		}
		System.out.println("data "+type+" : "+len);
		return new ResponseEntity<String>("CHECK ",HttpStatus.OK);
	}
	
	public ResponseEntity<?> showInfo(){
		if(new Random().nextInt()>0) {
			return new ResponseEntity<String>("OK",HttpStatus.OK);
		}else {
			return new ResponseEntity<Integer>(101,HttpStatus.OK);
		}
	}

}
