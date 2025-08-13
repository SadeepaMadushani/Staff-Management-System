package com.system;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
    private UserDAO userDAO;

    public void init() {
        userDAO = new UserDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    	//catch data from register.jsp
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String key = request.getParameter("key");
        
        
        //validate the secret key
        if(key.equals("Hs10-HR21-zJOY-54QWs")) {
        	User user = new User(0,email,password, 0);
            userDAO.registerUser(user);
            // Send a success response in JSON format
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().write("{\"status\": \"Success!\", \"message\": \"Successfully registered for the system.\"}");
        } else {
            // Handle the case when the key doesn't match
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().write("{\"status\": \"Error!\", \"message\": \"Registration failed due to an invalid key.\"}");
        }
        
        
    }
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Forward to JSP page
        RequestDispatcher dispatcher = request.getRequestDispatcher("register.jsp");
        dispatcher.forward(request, response);
    	
	}
	
}
