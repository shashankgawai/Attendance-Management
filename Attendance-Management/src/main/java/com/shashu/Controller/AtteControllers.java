package com.shashu.Controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.shashu.Service.AttendaceService;
import com.shashu.entitye.Attendance;
import com.shashu.entitye.ResponseStructure;

@RestController
@RequestMapping("/attendance")
public class AtteControllers {

	@Autowired
	private AttendaceService attendaceService;

	@PostMapping("/mark-att")
	public ResponseEntity<ResponseStructure<Attendance>> attendMark(@RequestBody Attendance attendance) {

		return attendaceService.attendMark(attendance);
	}

	@PutMapping("/update-att/{id}")
	public ResponseEntity<ResponseStructure<Attendance>> UpdateMark(@RequestBody Attendance attendance,
			@PathVariable int id) {
		return attendaceService.UpdateMark(attendance, id);
	}

	@GetMapping("/findbyId-attendance-record/{id}")
	public ResponseEntity<ResponseStructure<Attendance>> findByAttendance(@PathVariable int id) {
		return attendaceService.findByAttendance(id);
	}
	
	@GetMapping("/alldataByDate")
	public ResponseEntity<ResponseStructure<List<Attendance>>> getAttendanceDataByDate(
	    @RequestParam(required = false) 
	    @DateTimeFormat(pattern = "yyyy-MM-dd") 
	    LocalDate date) {
	    return attendaceService.findAllDataByDateAttendance(date);
	}
	
	@GetMapping("/allattendance")
	public ResponseEntity<ResponseStructure<List<Attendance>>> findAllDataAttendance() {
		return attendaceService.findAllDataAttendance();
	}
	
	@DeleteMapping("/deleteById/{id}")
	public ResponseEntity<ResponseStructure<Attendance>> deleteById(@PathVariable int id) {
		return attendaceService.deleteById(id);
	}

}
