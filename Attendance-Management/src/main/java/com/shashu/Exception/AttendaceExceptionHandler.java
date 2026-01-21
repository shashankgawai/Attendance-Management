package com.shashu.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.shashu.entitye.ResponseStructure;

@RestControllerAdvice
public class AttendaceExceptionHandler {

	@ExceptionHandler(AttendanceNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleANF(
			AttendanceNotFoundException attendanceNotFoundException) {
		ResponseStructure<String> structure = new ResponseStructure<String>();

		structure.setMessage(attendanceNotFoundException.getMessage());
		structure.setStautscode(HttpStatus.NOT_FOUND.value());
		structure.setData(null);

		return new ResponseEntity<ResponseStructure<String>>(structure, HttpStatus.NOT_FOUND);

	}
}
