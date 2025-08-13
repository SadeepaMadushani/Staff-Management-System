package com.system;

import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;


@WebServlet("/employee")
@MultipartConfig // This is necessary for handling file uploads
public class EmployeeServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
	private static final String UPLOAD_DIRECTORY = "uploads";
    private EmployeeDAO employeeDAO;

    public void init() {
    	employeeDAO = new EmployeeDAO();
    }
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
		String action = request.getParameter("action");
		
        switch (action) {
            case "create":
            	
                String emp_name = request.getParameter("emp_name");
                String address = request.getParameter("address");
                String birthdayStr = request.getParameter("birthday");
                String email = request.getParameter("email");
                String phone_number = request.getParameter("phone_number");
                int dep_id = Integer.parseInt(request.getParameter("dep_id"));
                int job_role = Integer.parseInt(request.getParameter("job_role"));
                int salary = Integer.parseInt(request.getParameter("salary"));
                

                // Handle the file upload
                Part filePart = request.getPart("dp_src"); // Retrieves 
                String fileName = extractFileName(filePart);

                // Save the uploaded file to the server
                String uploadPath = getServletContext().getRealPath("") + File.separator + UPLOAD_DIRECTORY;
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) {
                    uploadDir.mkdir(); // Create directory if not exists
                }
                filePart.write(uploadPath + File.separator + fileName);

                
                
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                java.util.Date birthday = null;
                try {
                    birthday = sdf.parse(birthdayStr);
                } catch (ParseException e) {
                    e.printStackTrace();  // Handle parse exception
                }
                
                String imagePath = UPLOAD_DIRECTORY + "/" + fileName;
                
                // Convert java.util.Date to java.sql.Date
                java.sql.Date sqlDate = new java.sql.Date(birthday.getTime());

     
                Employee employee = new  Employee(0,emp_name,address,sqlDate,email,phone_number,dep_id,job_role,salary,imagePath);
                employeeDAO.addEmployee(employee);
                
 
                // Send a success response in JSON format
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write("{\"status\": \"success\"}");
                //response.sendRedirect("register-success.jsp");
                break;
                
            case "update":
            	
            	// Fetch updated employee data from the form
                int emp_id = Integer.parseInt(request.getParameter("emp_id"));
                String updatedName = request.getParameter("emp_name");
                String updatedAddress = request.getParameter("address");
                String updatedBirthdayStr = request.getParameter("birthday");
                String updatedEmail = request.getParameter("email");
                String updatedPhoneNumber = request.getParameter("phone_number");
                int updatedDepId = Integer.parseInt(request.getParameter("dep_id"));
                int updatedJobRole = Integer.parseInt(request.getParameter("job_role"));
                int updatedSalary = Integer.parseInt(request.getParameter("salary"));
                Part updatedFilePart = request.getPart("dp_src");
               
                String updatedFileName = null;
                String updateImagePath = null;
                
                // Handle profile picture update
                if(updatedFilePart != null) {
                	updatedFileName = extractFileName(updatedFilePart);
                }

                String updateUploadPath = getServletContext().getRealPath("") + File.separator + UPLOAD_DIRECTORY;
                File updateUploadDir = new File(updateUploadPath);
                if (!updateUploadDir.exists()) {
                	updateUploadDir.mkdir(); // Create directory if it does not exist
                }
			
                if (updatedFileName != null && !updatedFileName.isEmpty()) {
                    // Save the new profile picture
                    updatedFilePart.write(updateUploadPath + File.separator + updatedFileName);
                    updateImagePath = UPLOAD_DIRECTORY + "/" + updatedFileName;
                }

                // Parse and convert birthday
                SimpleDateFormat Usdf = new SimpleDateFormat("yyyy-MM-dd");
                java.util.Date updateBirthday = null;
                try {
                	updateBirthday = Usdf.parse(updatedBirthdayStr);
                } catch (ParseException e) {
                    e.printStackTrace();  // Handle parse exception
                }
                
                // Convert java.util.Date to java.sql.Date
                java.sql.Date sqlUpdateDate = new java.sql.Date(updateBirthday.getTime());
  

                // Create the updated employee object
                Employee updatedEmployee = new Employee(emp_id, updatedName, updatedAddress, sqlUpdateDate, updatedEmail, updatedPhoneNumber, updatedDepId, updatedJobRole, updatedSalary, updateImagePath);

                // Call DAO method to update employee in the database
                employeeDAO.updateEmployee(updatedEmployee);

                // Send a success response in JSON format
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write("{\"status\": \"update-success\"}");
                break;
                
            case "delete":
            	
            	int deleteId = Integer.parseInt(request.getParameter("id"));
            	employeeDAO.deleteEmployee(deleteId);
                // Send success response
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write("{\"status\": \"success\", \"message\": \"Employee deleted successfully\"}");
                break;
        }
        
    }
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Fetch departments automatically when the page loads
        List<Employee> employees = employeeDAO.getAllEmployees();
        request.setAttribute("employees", employees);

        // Forward to JSP page
        RequestDispatcher dispatcher = request.getRequestDispatcher("employee.jsp");
        dispatcher.forward(request, response);
    	
	}
   
	// method to extract file name
	 private String extractFileName(Part part) {
	     String contentDisposition = part.getHeader("content-disposition");
	     for (String cd : contentDisposition.split(";")) {
	         if (cd.trim().startsWith("filename")) {
	             return cd.substring(cd.indexOf('=') + 2, cd.length() - 1);
	         }
	     }
	     return null;
	 }

}
