package com.system;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class DepartmentDAO {

	// method to create a department
    public void addDepartment(Department department) {
    	
        String INSERT_Department_SQL = "INSERT INTO department (dep_name) VALUES (?)";
        
        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(INSERT_Department_SQL)) {
                preparedStatement.setString(1, department.getDep_name());
                preparedStatement.executeUpdate();
        } catch (SQLException e) {
                e.printStackTrace();
        }
        
    }
    
    
    // method to update a department by ID
    public void updateDepartment(Department department) {

        String UPDATE_Department_SQL = "UPDATE department SET dep_name = ? WHERE dep_id = ?";
        
        try (Connection connection = DBConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_Department_SQL)) {
            // Set the new department name and department ID for the update query
            preparedStatement.setString(1, department.getDep_name());
            preparedStatement.setInt(2, department.getDep_id());
            // Execute the update statement
            int rowsUpdated = preparedStatement.executeUpdate();
            if (rowsUpdated > 0) {
                System.out.println("An existing department was updated successfully!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
    }
    
    
    // method to delete a department by ID
    public void deleteDepartment(int depId) {

        String DELETE_Department_SQL = "DELETE FROM department WHERE dep_id = ?";
        
        try (Connection connection = DBConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(DELETE_Department_SQL)) {
            // Set the department ID for the delete query
            preparedStatement.setInt(1, depId);
            // Execute the delete statement
            int rowsDeleted = preparedStatement.executeUpdate();
            if (rowsDeleted > 0) {
                System.out.println("A department was deleted successfully!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
    }
    
    // method to list all departments
    public List<Department> getAllDepartments() {
    	
        List<Department> departments = new ArrayList<>();
        String SELECT_ALL_Departments_SQL = "SELECT * FROM department";

        try (Connection connection = DBConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_Departments_SQL);
            ResultSet rs = preparedStatement.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("dep_id");
                String name = rs.getString("dep_name");

                Department department = new Department(id, name);
                departments.add(department);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return departments;
        
    }
   
}
