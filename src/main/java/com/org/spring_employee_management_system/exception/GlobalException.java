package com.org.spring_employee_management_system.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.org.spring_employee_management_system.response_structure.ResponseStructure;
@RestControllerAdvice
public class GlobalException {
	@ExceptionHandler(NameValidationException.class)
	
	public ResponseEntity<ResponseStructure<String>>nameValidationExceptionHandler(NameValidationException n)
	{
		ResponseStructure<String> rs=new ResponseStructure<String>();
		rs.setStatusCode(HttpStatus.BAD_REQUEST.value());
		rs.setMessage("message:"+n.getMessage());
		rs.setData(null);
		
		return new ResponseEntity<ResponseStructure<String>>(rs,HttpStatus.BAD_REQUEST);
	}
	
//	@ExceptionHandler(IdNotFoundException.class)
//	public ResponseEntity<ResponseStructure<String>>

}
