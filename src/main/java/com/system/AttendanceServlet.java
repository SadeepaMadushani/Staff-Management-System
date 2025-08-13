package com.system;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/attendance")
@MultipartConfig
public class AttendanceServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private AttendanceDAO attendanceDAO;

    public void init() {
        attendanceDAO = new AttendanceDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        System.out.println("action is call" + action);

        switch (action) {

            case "mark":
                String qrParam = request.getParameter("qr");
                if (qrParam != null && !qrParam.isEmpty()) {
                    int qr = Integer.parseInt(qrParam);
                    // attendanceDAO.markAttendance(qr);
                    String checkEmployeeSQL = "SELECT * FROM Employee WHERE emp_id = ?";
                    try (Connection connection = DBConnection.getConnection();
                            PreparedStatement preparedStatement = connection.prepareStatement(checkEmployeeSQL)) {
                        preparedStatement.setInt(1, qr);
                        ResultSet rs = preparedStatement.executeQuery();
                        if (!rs.next()) {
                            System.out.println("Employee not found.");
                            response.setContentType("application/json");
                            response.setCharacterEncoding("UTF-8");
                            response.getWriter().write("{\"status\": \"Error!\", \"message\": \"There is no Employee found under this QR.\"}");
                        } else {
                            String name = rs.getString("emp_name");
                            String dpSrc = rs.getString("dp_src");
                            String checkAttendanceSQL = "SELECT time_in, time_out FROM Attendance WHERE employee_id = ? AND date = ?";
                            try (PreparedStatement attendanceStmt = connection.prepareStatement(checkAttendanceSQL)) {
                                LocalDate currentDate = LocalDate.now();
                                attendanceStmt.setInt(1, qr);
                                attendanceStmt.setDate(2, java.sql.Date.valueOf(currentDate));
                                ResultSet attendanceStmtRs = attendanceStmt.executeQuery();
                                if (!attendanceStmtRs.next()) {
                                    String insertAttendanceSQL = "INSERT INTO Attendance (employee_id, date, time_in) VALUES (?, ?, ?)";
                                    try (PreparedStatement insateStatement = connection
                                            .prepareStatement(insertAttendanceSQL)) {
                                        insateStatement.setInt(1, qr);
                                        insateStatement.setDate(2, java.sql.Date.valueOf(currentDate));
                                        insateStatement.setObject(3, LocalDateTime.now());
                                        insateStatement.executeUpdate();
                                        // Create a JSON response
                                        String jsonResponse = "{"
                                                + "\"status\": \"Success\","
                                                + "\"name\": \"" + name + "\","
                                                + "\"dpSrc\": \"" + dpSrc + "\""
                                                + "}";

                                        // Send JSON response
                                        response.setContentType("application/json");
                                        response.setCharacterEncoding("UTF-8");
                                        response.getWriter().write(jsonResponse);
                                     
                                        System.out.println("Attendance marked with check-in time.");
                                    } catch (SQLException e) {
                                        e.printStackTrace();
                                        System.out.println(e);
                                        System.out.println("error in 3");
                                    }
                                } else {
                                    // Record exists for today, check can check out
                                    Time checkInTime = attendanceStmtRs.getTime("time_in");
                                    Time currentTime = new Time(System.currentTimeMillis());

                                    // Convert Time to LocalTime
                                    LocalTime checkInLocalTime = checkInTime.toLocalTime();
                                    LocalTime currentLocalTime = currentTime.toLocalTime();

                                    // Calculate the difference in minutes
                                    long diffMinutes = ChronoUnit.MINUTES.between(checkInLocalTime, currentLocalTime);

                                    if (diffMinutes >= 1) {
                                        String updateAttendanceSQL = "UPDATE Attendance SET time_out =? WHERE employee_id = ? AND date = ?";
                                        try (PreparedStatement updateStatement = connection
                                                .prepareStatement(updateAttendanceSQL)) {
                                            updateStatement.setObject(1, LocalDateTime.now());
                                            updateStatement.setInt(2, qr);
                                            updateStatement.setDate(3, java.sql.Date.valueOf(currentDate));
                                            updateStatement.executeUpdate();
                                            System.out.println("Attendance marked with check-in time.");
                                            String jsonResponse = "{"
                                                    + "\"status\": \"Success\","
                                                    + "\"name\": \"" + name + "\","
                                                    + "\"dpSrc\": \"" + dpSrc + "\""
                                                    + "}";
                                            // Send JSON response
                                            response.setContentType("application/json");
                                            response.setCharacterEncoding("UTF-8");
                                            response.getWriter().write(jsonResponse);
                                        } catch (SQLException e) {
                                            e.printStackTrace();
                                            System.out.println(e);
                                            System.out.println("error in 4");
                                        }
                                        System.out.println("Attendance updated with check-out time.");
                                    } else {
                                        response.setContentType("application/json");
                                        response.setCharacterEncoding("UTF-8");
                                        response.getWriter().write("{\"status\": \"Error!\", \"message\": \"Check-out not allowed yet. Less than 30 minutes since check-in.\"}");
                                        System.out.println("Check-out not allowed yet. Less than 30 minutes since check-in.");
                                    }

                                }
                            } catch (SQLException e) {
                                e.printStackTrace();
                                System.out.println(e);
                                System.out.println("error in 2");
                            }
                        }
                    } catch (SQLException e) {
                        e.printStackTrace();
                        System.out.println(e);
                        System.out.println("error in 1");
                    }
                }
                break;

            case "update":
                int updateId = Integer.parseInt(request.getParameter("id"));
                String updateDateStr = request.getParameter("date");
                String timeInStr = request.getParameter("timeIn");
                String timeOutStr = request.getParameter("timeOut");

                // Time parsing using both HH:mm and HH:mm:ss formats
                LocalTime timeIn;
                LocalTime timeOut;
                DateTimeFormatter timeFormatterWithSeconds = DateTimeFormatter.ofPattern("HH:mm:ss");
                DateTimeFormatter timeFormatterWithoutSeconds = DateTimeFormatter.ofPattern("HH:mm");

                try {
                    // Try parsing with seconds first
                    timeIn = LocalTime.parse(timeInStr, timeFormatterWithSeconds);
                } catch (DateTimeParseException e) {
                    // If that fails, try parsing without seconds
                    timeIn = LocalTime.parse(timeInStr, timeFormatterWithoutSeconds);
                }

                try {
                    // Try parsing with seconds first
                    timeOut = LocalTime.parse(timeOutStr, timeFormatterWithSeconds);
                } catch (DateTimeParseException e) {
                    // If that fails, try parsing without seconds
                    timeOut = LocalTime.parse(timeOutStr, timeFormatterWithoutSeconds);
                }

                // Convert LocalTime to java.sql.Time
                java.sql.Time sqlTimeIn = java.sql.Time.valueOf(timeIn.toString() + ":00"); // Append ":00" for seconds
                java.sql.Time sqlTimeOut = java.sql.Time.valueOf(timeOut.toString() + ":00"); // Append ":00" for seconds
                                                                                              

                java.sql.Date updateDate = java.sql.Date.valueOf(updateDateStr);
                
                Attendance updatedAttendance = new Attendance(updateId,0,"","", updateDate, sqlTimeIn, sqlTimeOut);
                attendanceDAO.updateAttendance(updatedAttendance);

                // Send success response
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter()
                        .write("{\"status\": \"success\", \"message\": \"Department updated successfully\"}");
                break;

            case "delete":
                int deleteId = Integer.parseInt(request.getParameter("id"));
                attendanceDAO.deleteAttendance(deleteId);
                // Send success response
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter()
                        .write("{\"status\": \"success\", \"message\": \"Department deleted successfully\"}");
                break;
        }

    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Fetch departments automatically when the page loads
        List<Attendance> attendances = attendanceDAO.getAllAttendance();
        ;
        request.setAttribute("attendances", attendances);
        // Forward to JSP page
        RequestDispatcher dispatcher = request.getRequestDispatcher("attendance.jsp");
        dispatcher.forward(request, response);
    }

}
