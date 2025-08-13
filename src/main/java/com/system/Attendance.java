package com.system;

import java.sql.Date;
import java.sql.Time;

public class Attendance extends Employee{
	
	private int id; 
    private int employeeId; 
    private java.sql.Date date;
    private java.sql.Time checkInTime;
    private java.sql.Time checkOutTime;
    
	public Attendance(int id, int employeeId, String emp_name, String dp_src, Date date, Time checkInTime, Time checkOutTime) {
		super(employeeId,emp_name,dp_src);
		this.id = id;
		this.employeeId = employeeId;
		this.date = date;
		this.checkInTime = checkInTime;
		this.checkOutTime = checkOutTime;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public java.sql.Date getDate() {
		return date;
	}

	public void setDate(java.sql.Date date) {
		this.date = date;
	}

	public java.sql.Time getCheckInTime() {
		return checkInTime;
	}

	public void setCheckInTime(java.sql.Time checkInTime) {
		this.checkInTime = checkInTime;
	}

	public java.sql.Time getCheckOutTime() {
		return checkOutTime;
	}

	public void setCheckOutTime(java.sql.Time checkOutTime) {
		this.checkOutTime = checkOutTime;
	}
    
}
