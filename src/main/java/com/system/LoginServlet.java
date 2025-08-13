package com.system;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // catch data from login.jsp
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        List<Object> validationResult = validateUser(username, password);
        boolean isValid = (Boolean) validationResult.get(0);
        Integer userId = (Integer) validationResult.get(1);

        if (isValid) {
            // If valid, create session and redirect to a welcome page
            HttpSession session = request.getSession();
            session.setAttribute("username", username);
            session.setAttribute("userId", userId);
            response.sendRedirect("dashboard");// redirect to dash board
        } else {
            // If invalid, redirect back to login with error
            response.sendRedirect("login?error=Invalid username or password");
        }
    }

    private List<Object> validateUser(String username, String password) {
        List<Object> result = new ArrayList<>();
        String sql = "SELECT * FROM user WHERE user_email = ? AND password = ?";

        // Initialize the list with false validity and null user ID
        result.add(false); // index 0 will store validity (Boolean)
        result.add(null); // index 1 will store user ID (Integer)

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            // Set parameters for the prepared statement
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password); // This assumes passwords are stored in plain text

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                result.set(0, true); // Set validity to true at index 0
                result.set(1, resultSet.getInt("user_id")); // Set user ID at index 1
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Forward to JSP page
        RequestDispatcher dispatcher = request.getRequestDispatcher("login.jsp");
        dispatcher.forward(request, response);

    }

}
