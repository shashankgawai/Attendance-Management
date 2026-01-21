package com.shashu.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.shashu.Exception.AttendanceNotFoundException;
import com.shashu.Repositry.AttendanceRepo;
import com.shashu.entitye.Attendance;
import com.shashu.entitye.ResponseStructure;

@Service
public class AttendaceService {

	@Autowired
	private AttendanceRepo repo;

	
	//FOR DATA INSERATION
	public ResponseEntity<ResponseStructure<Attendance>> attendMark(Attendance attendance) {
		ResponseStructure<Attendance> structure = new ResponseStructure<Attendance>();
		structure.setMessage("SuccessFully Add Attendance...!");
		structure.setData(repo.save(attendance));
		structure.setStautscode(HttpStatus.CREATED.value());

		return new ResponseEntity<ResponseStructure<Attendance>>(structure, HttpStatus.CREATED);
	}

	//FOR DATA UPDATE
	public ResponseEntity<ResponseStructure<Attendance>> UpdateMark(Attendance attendance, int id) {

		ResponseStructure<Attendance> structure = new ResponseStructure<Attendance>();

		Optional<Attendance> recAttendace = repo.findById(id);

		if (recAttendace.isPresent()) {

			Attendance exitattedance = recAttendace.get();

			exitattedance.setName(attendance.getName());
			exitattedance.setStatus(attendance.getStatus());
			exitattedance.setRemark(attendance.getRemark());

			repo.save(exitattedance);

			structure.setMessage("SuccessFully Update Attendance...!");
			structure.setData(exitattedance);
			structure.setStautscode(HttpStatus.OK.value());

			return new ResponseEntity<ResponseStructure<Attendance>>(structure, HttpStatus.OK);
		}

		throw new AttendanceNotFoundException(id + " : Provided Id Is Wrong...!");

	}

	//FOR DATA FINDBYID
	public ResponseEntity<ResponseStructure<Attendance>> findByAttendance(int id) {

		ResponseStructure<Attendance> structure = new ResponseStructure<Attendance>();

		Optional<Attendance> recAttendace = repo.findById(id);

		if (recAttendace.isPresent()) {

			structure.setMessage("Record Was Found...!");
			structure.setData(recAttendace.get());
			structure.setStautscode(HttpStatus.OK.value());

			return new ResponseEntity<ResponseStructure<Attendance>>(structure, HttpStatus.OK);

		}

		throw new AttendanceNotFoundException(id + " : Provided Id Is Wrong...!");

	}

	//FOR FIND BY DATA USING DATE
	public ResponseEntity<ResponseStructure<List<Attendance>>> findAllDataByDateAttendance(LocalDate date) {
		ResponseStructure<List<Attendance>> structure = new ResponseStructure<List<Attendance>>();
		List<Attendance> recAttendances = repo.findAll();
		if (recAttendances.size() > 0) {
			structure.setMessage("All Records are Found Up to this Date..." + date);
			structure.setData(recAttendances);
			structure.setStautscode(HttpStatus.OK.value());

			return new ResponseEntity<ResponseStructure<List<Attendance>>>(structure, HttpStatus.OK);
		}
		throw new AttendanceNotFoundException(" Attedance not Found Up to Date...!" + date);

	}
	
	// FOR FIND ALL DATA
	public ResponseEntity<ResponseStructure<List<Attendance>>> findAllDataAttendance() {
		ResponseStructure<List<Attendance>> structure = new ResponseStructure<List<Attendance>>();
		List<Attendance> recAttendances = repo.findAll();
		if (recAttendances.size() > 0) {
			structure.setMessage("All Records are Found...!");
			structure.setData(recAttendances);
			structure.setStautscode(HttpStatus.OK.value());

			return new ResponseEntity<ResponseStructure<List<Attendance>>>(structure, HttpStatus.OK);
		}
		throw new AttendanceNotFoundException(" Attedance not Found...");

	}
	
	//FIND BY ID DELETE
	public ResponseEntity<ResponseStructure<Attendance>> deleteById(int id) {

		ResponseStructure<Attendance> structure = new ResponseStructure<Attendance>();

		Optional<Attendance> recAttendace = repo.findById(id);

		if (recAttendace.isPresent()) {
			repo.deleteById(id);
			structure.setMessage(" Deleted Data SuccesssFully..!");
//			structure.setData("Attendance Deleted Successfully");
			structure.setStautscode(HttpStatus.OK.value());

			return new ResponseEntity<ResponseStructure<Attendance>>(structure, HttpStatus.OK);

		}

		throw new AttendanceNotFoundException(id + " : Provided Id Is Wrong It's Not Found...!");

	}
	

}
