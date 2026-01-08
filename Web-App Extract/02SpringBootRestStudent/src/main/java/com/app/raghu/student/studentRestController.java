package com.app.raghu.student;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/student")
public class studentRestController {
	
//	1.fetch data
	@GetMapping("/fetch")
	public ResponseEntity<String> getStudent(){
		ResponseEntity<String> response=new ResponseEntity<String>(
				"FROM FETCH OPERATION",
				HttpStatus.OK
				);
		return response;
	}
//	2.create data
	@PostMapping("/create")
	public ResponseEntity<String> createStudent(){
		ResponseEntity<String> response=new ResponseEntity<String>(
				"FROM CREATE OPERATION",
				HttpStatus.OK
				);
		return response;
	}
	
//	3.update data
		@PutMapping("/update")
		public ResponseEntity<String> updateStudent(){
			ResponseEntity<String> response=new ResponseEntity<String>(
					"FROM UPDATE OPERATION",
					HttpStatus.OK
					);
			return response;
		}
//	4.delete date
			@DeleteMapping("/remove")
			public ResponseEntity<String> removeStudent(){
				ResponseEntity<String> response=new ResponseEntity<String>(
						"FROM REMOVE OPERATION",
						HttpStatus.OK
						);
				return response;
			}
//	5.partially update date
				@PatchMapping("/modify")
				public ResponseEntity<String> modifyStudent(){
					ResponseEntity<String> response=new ResponseEntity<String>(
							"FROM FETCH OPERATION",
							HttpStatus.OK
							);
					return response;
				}

      }
