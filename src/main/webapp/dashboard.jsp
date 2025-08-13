<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%
    HttpSession httpSession = request.getSession(false);
    String username = (String) httpSession.getAttribute("username");
    Integer userId = (Integer) httpSession.getAttribute("userid");

    if (username == null) {
        response.sendRedirect("login");
        return;
    }
%>
<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
    <title>Dashboard</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">
    <style>
        .user-info {
            display: flex;
            align-items: center;
            justify-content: space-between;
            font-family: Arial;
        }
    </style>
</head>

<body class="bg-2">

    <div class="header bg">
        <nav>
            <div class="nav_logo">HR System.</div>
            <ul class="nav_links">
                <li class="link"><a href="dashboard">Dashboard</a></li>
                <li class="link"><a href="employee">Employee</a></li>
                <li class="link"><a href="attendance">Attendance</a></li>
                <li class="link"><a href="category">Category</a></li>
                <li class="link"><a href="logout">Logout</a></li>
            </ul>
        </nav>
    </div>

    <div class="container">
        <div class="row mt-4 mb-2" id="add-form" style="display: block;">
            <div class="card" style="width: 100%;">
                <div class="card-body">
                    <div class="user-info">
                        <input type="hidden" name="action" value="create">
                        <h2>Welcome ${username}</h2>
                        <div class="action">
                            <button class="update-btn emp-update-btn">
                                <i class="fa-solid fa-pen"></i>
                            </button>
                            <button class="delete-btn" onclick="deleteUser(${userId})">
                                <i class="fa-solid fa-trash"></i>
                            </button>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/script.js"></script>

    <script type="text/javascript">

        function removeUpdate() {
            document.getElementById("update-form").style.display = "none";
            document.getElementById("add-form").style.display = "block";
        }

        function deleteUser(id) {
            confPopup("Are you sure?", "Do you really want to delete? This process can't be undone.", function () {
                var formData = {
                    action: 'delete',
                    id: id
                };

                $.ajax({
                    url: 'dashboard', // URL of the servlet
                    type: 'POST',
                    data: formData,
                    success: function (response) {
                        infoPopup("Success!", "Your account deletion was successful.");
                        console.log(response);
                    },
                    error: function (xhr) {
                        infoPopup("Error!", "Your account deletion failed! Please try again.");
                        console.log(xhr.responseText);
                    }
                });
            });
        }

        $(document).ready(function () {
            $('#emp-update').on('submit', function (event) {
                event.preventDefault();
                var formData = new FormData(this);

                $.ajax({
                    url: 'employee', // Servlet URL
                    type: 'POST',
                    data: formData,
                    processData: false,
                    contentType: false,
                    success: function (response) {
                        infoPopup("Success!", "Employee addition was successful.");
                        console.log(response);
                    },
                    error: function (xhr) {
                        infoPopup("Error!", "Employee addition failed! Please try again.");
                        console.log(xhr.responseText);
                    }
                });
            });
        });
    </script>

</body>

</html>
