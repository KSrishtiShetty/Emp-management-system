package com.org.spring_employee_management_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.org.spring_employee_management_system.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
	List<Employee> findAllByOrderBySalaryAsc();

	List<Employee> findByNameContainingIgnoreCase(String name);
	

}
