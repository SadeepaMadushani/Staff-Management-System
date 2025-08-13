package com.system;

import java.io.IOException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/category")
@MultipartConfig
public class CategoryServlet extends HttpServlet {
	
    private static final long serialVersionUID = 1L;
    private DepartmentDAO departmentDAO;
    private JobRoleDAO jobroleDAO;

    public void init() {
        departmentDAO = new DepartmentDAO();
        jobroleDAO = new JobRoleDAO();

    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        switch (action) {
        
            case "dep_create":

                String name = request.getParameter("name");

                Department department = new Department(0, name);
                departmentDAO.addDepartment(department);

                // Send a success response in JSON format
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write("{\"status\": \"success\"}");
                break;

            case "dep_update":

                // Handle Update operation
                int updateId = Integer.parseInt(request.getParameter("dep_id"));
                String updatedName = request.getParameter("name");

                Department updatedDepartment = new Department(updateId, updatedName);
                departmentDAO.updateDepartment(updatedDepartment);

                // Send success response
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write("{\"status\": \"success\", \"message\": \"Department updated successfully\"}");
                break;

            case "dep_delete":

            	// Handle Delete operation
                int deleteId = Integer.parseInt(request.getParameter("dep_id"));

                departmentDAO.deleteDepartment(deleteId);

                // Send success response
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write("{\"status\": \"success\", \"message\": \"Department deleted successfully\"}");
                break;

            case "job_create":
            	
            	// Handle Create operation
                String jobName = request.getParameter("name");

                JobRole jobrole = new JobRole(0, jobName);
                jobroleDAO.addJobRole(jobrole);

                // Send a success response in JSON format
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write("{\"status\": \"success\"}");
                break;

            case "job_update":

                // Handle Update operation
                int updatejobId = Integer.parseInt(request.getParameter("job_id"));
                String updatedjobName = request.getParameter("name");

                JobRole updatedjobrole = new JobRole(updatejobId, updatedjobName);
                jobroleDAO.updateJobRole(updatedjobrole);

                // Send success response
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write("{\"status\": \"success\", \"message\": \"Job role updated successfully\"}");
                break;

            case "job_delete":
            	
            	// Handle Delete operation
                int deleteJobId = Integer.parseInt(request.getParameter("job_id"));

                jobroleDAO.deleteJobRole(deleteJobId);

                // Send success response
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write("{\"status\": \"success\", \"message\": \"Job role deleted successfully\"}");
                break;

        }

    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {

        // Fetch departments automatically when the page loads
        List<Department> departments = departmentDAO.getAllDepartments();
        request.setAttribute("departments", departments);

        List<JobRole> jobroles = jobroleDAO.getAllJobRoles();
        request.setAttribute("jobroles", jobroles);

        // Forward to JSP page
        RequestDispatcher dispatcher = request.getRequestDispatcher("category.jsp");
        dispatcher.forward(request, response);

    }

}
