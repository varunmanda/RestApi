package com.nt.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.Model.Employee;

@RestController
@RequestMapping("/Employee")
public class EmployeeController {
	
	@GetMapping("/Save")
	public ResponseEntity<Employee> ShowEmployee(){
		Employee emp = new Employee(1,"pavan","Developer",500000.0);
		return new ResponseEntity<Employee>(emp,HttpStatus.OK);
	}

}
