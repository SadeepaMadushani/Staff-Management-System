package com.system;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JobRoleDAO {

	// method to create a job-role
    public void addJobRole(JobRole role) {

        String INSERT_JobRole_SQL = "INSERT INTO job_role (job_name) VALUES (?)";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(INSERT_JobRole_SQL)) {
            preparedStatement.setString(1, role.getJob_name());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    // method to update a job-role
    public void updateJobRole(JobRole role) {

        String UPDATE_JobRole_SQL = "UPDATE job_role SET job_name = ? WHERE job_id = ?";
        
        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_JobRole_SQL)) {
            preparedStatement.setString(1, role.getJob_name());
            preparedStatement.setInt(2, role.getJob_id());
            int rowsUpdated = preparedStatement.executeUpdate();
            if (rowsUpdated > 0) {
                System.out.println("An existing department was updated successfully!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    // method to delete a job-role
    public void deleteJobRole(int jobId) {
    	
        String DELETE_JobRole_SQL = "DELETE FROM job_role WHERE job_id = ?";
        
        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(DELETE_JobRole_SQL)) {

            // Set the department ID for the delete query
            preparedStatement.setInt(1, jobId);

            // Execute the delete statement
            int rowsDeleted = preparedStatement.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("A department was deleted successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    // method to list all job-roles
    public List<JobRole> getAllJobRoles() {
    	
        List<JobRole> jobRoles = new ArrayList<>();
        String SELECT_ALL_JobRoles_SQL = "SELECT * FROM job_role";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_JobRoles_SQL);
                ResultSet rs = preparedStatement.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("job_id");
                String name = rs.getString("job_name");
                JobRole role = new JobRole(id, name);
                jobRoles.add(role);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return jobRoles;
    }

}
