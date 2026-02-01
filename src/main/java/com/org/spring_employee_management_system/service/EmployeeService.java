package com.org.spring_employee_management_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.org.spring_employee_management_system.dao.EmployeeDao;
import com.org.spring_employee_management_system.entity.Employee;
import com.org.spring_employee_management_system.exception.NameValidationException;
import com.org.spring_employee_management_system.repository.EmployeeRepository;
@Service
public class EmployeeService {
	@Autowired
	private EmployeeDao employeeDao;
	@Autowired
	private EmployeeRepository er;

	public Employee saveEmployeeService(Employee emp) {
		if(emp.getName()==null)
		{
			throw new NameValidationException("name cannot be null");
		}
		
		return employeeDao.saveEmployeeDao(emp);
	}
	public Employee getEmployeeByIdService(int id )
	{
		return employeeDao.getEmployeeByIdDao(id);
	}
	
	public List<Employee> getAllEmployeeBasedOnSalaryAscService() {
		return er.findAllByOrderBySalaryAsc();
		
	}
	public List<Employee> getAllEmployeeService() {
		
		return  employeeDao.getAllEmployeeDao();
	}
	//dlete
	public String deleteEmployeeByIdService(int id)
	{
		return employeeDao.deleteEmployeeByIdDao(id);
	}
	
	//update
	public Employee updateEmployeeService(Employee emp)
	{
		return employeeDao.updateEmployee(emp);
	}
	//this is responsible to filter name
	public List<Employee> filterEmployeeBasedOnName(String name)
	{
		return er.findByNameContainingIgnoreCase(name);
	}

}
