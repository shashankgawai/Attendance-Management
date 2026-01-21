package com.shashu.Repositry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shashu.entitye.Attendance;

@Repository
public interface AttendanceRepo extends JpaRepository<Attendance, Integer> {

}
