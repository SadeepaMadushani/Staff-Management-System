package com.system;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;


public class AttendanceDAO {
	
	 public void deleteAttendance(int id) {
	      String DELETE_ATTENDANCE_SQL = "DELETE FROM attendance WHERE id = ?";
	        try (Connection connection = DBConnection.getConnection();
	                PreparedStatement preparedStatement = connection.prepareStatement(DELETE_ATTENDANCE_SQL)) {
	        		preparedStatement.setInt(1, id);
	                preparedStatement.executeUpdate();
	        } catch (SQLException e) {
	                e.printStackTrace();
	        } 
	 }
	 
	 public void updateAttendance(Attendance attendance) {
	      String UPDATE_ATTENDANCE_SQL = "UPDATE attendance SET date = ?, time_in = ?, time_out = ? WHERE id = ?";
	      System.out.println(UPDATE_ATTENDANCE_SQL);
	        try (Connection connection = DBConnection.getConnection();
	                PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_ATTENDANCE_SQL)) {
		            // Set the parameters for the update statement
	        		preparedStatement.setDate(1, attendance.getDate());
	        		preparedStatement.setTime(2, attendance.getCheckInTime());
	        		preparedStatement.setTime(3, attendance.getCheckOutTime());
	        		preparedStatement.setInt(4, attendance.getId());
	                preparedStatement.executeUpdate();
	        } catch (SQLException e) {
	                e.printStackTrace();
	        } 
	 }
	 
	 
	 public List<Attendance> getAllAttendance() {
	        List<Attendance> attendances = new ArrayList<>();
	        String SELECT_ALL_Attendance_SQL = "SELECT * FROM attendance,employee WHERE attendance.employee_id = employee.emp_id";

	        try (Connection connection = DBConnection.getConnection();
	             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_Attendance_SQL);
	             ResultSet rs = preparedStatement.executeQuery()) {

	            while (rs.next()) {
	                int id = rs.getInt("id");
	                int empId = rs.getInt("employee_id");
	                String empName = rs.getString("emp_name");
	                String dp = rs.getString("dp_src");
	                Date date = rs.getDate("date");
	                Time timeIn = rs.getTime("time_in");
	                Time timeOut = rs.getTime("time_out");
	                Attendance attendance = new Attendance(id, empId,empName,dp, date, timeIn, timeOut);
	                
	                attendances.add(attendance);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        
		return attendances;
	
	 }
	 

}
