package com.org.spring_employee_management_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.org.spring_employee_management_system.entity.Employee;
import com.org.spring_employee_management_system.response_structure.ResponseStructure;
import com.org.spring_employee_management_system.service.EmployeeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@CrossOrigin("*")
@RestController
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@Operation(summary="this post method for employee", description="This is post method")
	@ApiResponses({
		@ApiResponse(responseCode="201", description="data is store succesfully"),
		@ApiResponse(responseCode="404", description="data is not store succesfully")
	})
	//fetch all data
	
	@PostMapping("/qspiders/employees")
	public ResponseEntity<ResponseStructure<Employee>> saveEmployee(@RequestBody Employee emp)
	{
		ResponseStructure <Employee> rs=new ResponseStructure<>();
		rs.setStatusCode(HttpStatus.CREATED.value());
		rs.setMessage("Employee saved successfully");
		Employee e=employeeService.saveEmployeeService(emp);
		rs.setData(e);
		return new ResponseEntity<ResponseStructure<Employee>>(rs,HttpStatus.CREATED);
	}
	
	//fetch data by id
	
	@GetMapping("/qspiders/employees/{id}")
	public ResponseEntity<ResponseStructure<Employee>> getEmployeeByIdController(@PathVariable int id)
	{
		Employee emp=employeeService.getEmployeeByIdService(id);
		if(emp!=null)
		{
			ResponseStructure <Employee> rs=new ResponseStructure<>();
			rs.setStatusCode(HttpStatus.OK.value());
			rs.setMessage("data fetched successfully");
			
			rs.setData(emp);
			return new ResponseEntity<ResponseStructure<Employee>>(rs,HttpStatus.OK);
		}
		else
		{
			ResponseStructure <Employee> rs=new ResponseStructure<>();
			rs.setStatusCode(HttpStatus.NOT_FOUND.value());
			rs.setMessage("given data not found");
			
			rs.setData(emp);
			return new ResponseEntity<ResponseStructure<Employee>>(rs,HttpStatus.NOT_FOUND);
		}
		
	}
	//design endpoint to seach all employee details based on salary(asc order)
	
	@GetMapping("/qspiders/employee/search")
	public List<Employee> getAllEmployeeBasedOnSalaryController()
	{
	 return employeeService.getAllEmployeeBasedOnSalaryAscService(); 	
	}
	
	//design endpoint to fetch all employee details
	@GetMapping("qspiders/employee/getAll")
	public List<Employee> getAllEmployee()
	{
		return employeeService.getAllEmployeeService();
	}
	
	
	///delete by id
	@DeleteMapping("/qspiders/employee/delete/{id}")
	public String deleteEmployeeByIdController(@PathVariable int id)
	{
		return employeeService.deleteEmployeeByIdService(id);
	}

	//update
	@PutMapping("/qspiders/employee")
	public Employee updateEmployeeController(@RequestBody Employee emp)
	{
		return employeeService.updateEmployeeService(emp);
	}
	
	//design end point to filter employee based on name
	@GetMapping("/qspider/employee/filter/{name}")
	public List<Employee> filterEmployeeNameController(@PathVariable String name)
	{
		return employeeService.filterEmployeeBasedOnName(name);
	}
	
}
