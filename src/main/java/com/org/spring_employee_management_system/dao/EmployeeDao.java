package com.org.spring_employee_management_system.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;

import com.org.spring_employee_management_system.entity.Employee;
import com.org.spring_employee_management_system.repository.EmployeeRepository;
@Service
public class EmployeeDao {
	@Autowired
	private EmployeeRepository employeeRepository;

	public Employee saveEmployeeDao(Employee emp) {
		// TODO Auto-generated method stub
		return employeeRepository.save(emp);
	}
	
	//this method is responsible to fetch data based on id
		
		public Employee getEmployeeByIdDao(int id )
		{
			Optional<Employee> emp = employeeRepository.findById(id);
			if(emp.isPresent())
			{
				return emp.get();
			}
			else
				return null;
			
		}

		public List<Employee> getAllEmployeeDao() {
			// TODO Auto-generated method stub
			return employeeRepository.findAll();
		}
		//design a method to delete record
		
		public String deleteEmployeeByIdDao(int id)
		{
			Optional<Employee> emp = employeeRepository.findById(id);
			if(emp.isPresent())
			{
				Employee e=emp.get();
				employeeRepository.delete(e);
				
				return "employee data is deleted";
			}
			else
			{
			 return "id not found";	
			}
		}
		//design method to update the record
		public Employee updateEmployee(Employee emp)
		{
			return employeeRepository.save(emp);
		}

		
}
