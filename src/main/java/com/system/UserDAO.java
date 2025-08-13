package com.system;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UserDAO {
	
	// method to create a user
    public void registerUser(User user) {
    	
        String INSERT_USERS_SQL = "INSERT INTO user (user_id,user_email,password,role) VALUES (0, ?, ?, 0)";
        try (Connection connection = DBConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(INSERT_USERS_SQL)) {
            preparedStatement.setString(1, user.getUser_email());
            preparedStatement.setString(2, user.getPassword());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
    }
    
    // method to update a user
    public void updateUser(User user) {
    	
        String Update_USERS_SQL = "UPDATE user  SET user_email = ?, password = ?, role = 0 WHERE user_id = ?";
        try (Connection connection = DBConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(Update_USERS_SQL)) {
        	preparedStatement.setString(1, user.getUser_email());
            preparedStatement.setString(2, user.getPassword());
            preparedStatement.setInt(3, user.getUser_id());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
    }
    
    // method to delete a user
    public void deleteUser(int id) {

        String DELETE_USER_SQL = "DELETE FROM user WHERE user_id = ?";
        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(DELETE_USER_SQL)) {
        		preparedStatement.setInt(1, id);
                preparedStatement.executeUpdate();
        } catch (SQLException e) {
                e.printStackTrace();
        } 
        
  	}
    
}