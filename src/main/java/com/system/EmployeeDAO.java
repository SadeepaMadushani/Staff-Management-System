package com.system;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

   // method to create a employee
   public void addEmployee(Employee employee) {

	   
      String INSERT_Employee_SQL = "INSERT INTO employee (emp_name,address,dob,email,mobile,dep_id,job_id,salary,dp_src) VALUES (?,?,?,?,?,?,?,?,?)";
      Connection connection = DBConnection.getConnection();
      
      try (PreparedStatement preparedStatement = connection.prepareStatement(INSERT_Employee_SQL)) {
    	    preparedStatement.setString(1, employee.getEmp_name());
            preparedStatement.setString(2, employee.getAddress());
            preparedStatement.setDate(3, (Date)employee.getDob());
            preparedStatement.setString(4, employee.getEmail());
            preparedStatement.setString(5, employee.getMobile());
            preparedStatement.setInt(6, employee.getDep_id());
            preparedStatement.setInt(7, employee.getJob_id());
            preparedStatement.setInt(8, employee.getSalary());
            preparedStatement.setString(9, employee.getDp_src());
            preparedStatement.executeUpdate();
      } catch (SQLException e) {
            e.printStackTrace();
      }
    

   }

   // method to update a employee
   public void updateEmployee(Employee employee) {
	   
	    String UPDATE_SQL = "UPDATE employee SET emp_name = ?, address = ?, dob = ?, email = ?, mobile = ?, dep_id = ?, job_id = ?, salary = ?, dp_src = ? WHERE emp_id = ?";
	    Connection connection = DBConnection.getConnection();
	    
	    try (PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_SQL)) {
	    	 preparedStatement.setString(1, employee.getEmp_name());
	    	 preparedStatement.setString(2, employee.getAddress());
	    	 preparedStatement.setDate(3, (Date)employee.getDob());
	    	 preparedStatement.setString(4, employee.getEmail());
	    	 preparedStatement.setString(5, employee.getMobile());
	    	 preparedStatement.setInt(6, employee.getDep_id());
	    	 preparedStatement.setInt(7, employee.getJob_id());
	    	 preparedStatement.setInt(8, employee.getSalary());
	    	 preparedStatement.setString(9, employee.getDp_src());
	    	 preparedStatement.setInt(10, employee.getEmp_id());
	        
	    	 preparedStatement.executeUpdate();
	    } catch (SQLException e) {
	        e.printStackTrace();  // Handle exception
	    }
	    
	}

   // method to delete a employee
   public void deleteEmployee(int empId) {
	   
      String DELETE_Employee_SQL = "DELETE FROM employee WHERE emp_id = ?";
      try (Connection connection = DBConnection.getConnection();
              PreparedStatement preparedStatement = connection.prepareStatement(DELETE_Employee_SQL)) {
      		  preparedStatement.setInt(1, empId);
              preparedStatement.executeUpdate();
      } catch (SQLException e) {
              e.printStackTrace();
      } 
      
	}

   // method to get list of all employees
   public List<Employee> getAllEmployees() {
	   
      List<Employee> employees = new ArrayList<>();
      String SELECT_ALL_Employees_SQL = "SELECT * FROM employee";
      
      
      try (Connection connection = DBConnection.getConnection();
              PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_Employees_SQL);
              ResultSet rs = preparedStatement.executeQuery()) {

             while (rs.next()) {
                 int id = rs.getInt("emp_id");
                 String name = rs.getString("emp_name");
                 String address = rs.getString("address");
                 Date dob = rs.getDate("dob");
                 String email = rs.getString("email");
                 String mobile = rs.getString("mobile");
                 int depID = rs.getInt("dep_id");
                 int jobID = rs.getInt("job_id");
                 int salary = rs.getInt("salary");
                 String dp = rs.getString("dp_src");
                 Employee employee = new Employee(id, name, address, dob, email, mobile, depID, jobID, salary, dp);
                 employees.add(employee);
             }
             
      }catch(SQLException e) {
          e.printStackTrace();
      }

      return  employees;
      

   }


}
