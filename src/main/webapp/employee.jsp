<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%
    HttpSession httpSession = request.getSession(false);
    String username = (String) httpSession.getAttribute("username");
    if (username == null) {
        response.sendRedirect("login");
        return;
    }
%>
<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
    <title>Insert title here</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">
    <style>
        .row {
            display: flex;
            flex-wrap: wrap;
        }

        .emp-box {
            display: flex;
            height: 200px;
        }

        .emp-box .info {
            align-items: center;
        }

        .emp-box .new-form-1 {
            display: flex;
            align-items: center;
        }

        .emp-box .form-grid {
            margin-bottom: 0;
        }

        .profile img {
            height: 100%;
            width: auto;
            margin-right: 2rem;
            border-radius: 50%;
        }

        .mb-2 {
            margin-bottom: 4rem;
        }

        .action {
            position: absolute;
            right: 0;
            top: 0;
            padding: 20px;
        }

        .p-r {
            position: relative;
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
                    <form id="add-emp" enctype="multipart/form-data">
                        <div class="form-grid">

                            <input type="hidden" name="action" value="create">

                            <div class="col-md-6">
                                <label for="emp-name" class="form-label">Employee Name</label>
                                <input type="text" class="form-input" name="emp_name" id="emp_name" required>

                            </div>

                            <div class="col-md-6">
                                <label for="address" class="form-label">Address</label>
                                <input type="text" class="form-input" name="address" id="address" required>
                            </div>

                            <div class="col-md-6">
                                <label for="birthday" class="form-label">Birthday</label>
                                <input type="date" class="form-input" name="birthday" id="birthday" required>
                            </div>

                            <div class="col-md-6">
                                <label for="email" class="form-label">Email</label>
                                <input type="email" class="form-input" name="email" id="email" required>
                            </div>

                            <div class="col-md-6">
                                <label for="phone_number" class="form-label">Phone Number</label>
                                <input type="text" class="form-input" name="phone_number" id="phone_number"
                                    pattern="[0-9]{10,10}" required>
                            </div>

                            <div class="col-md-6">
                                <label for="dep_id" class="form-label">Department</label>
                                <input type="number" class="form-input" name="dep_id" id="dep_id" required>
                            </div>

                            <div class="col-md-6">
                                <label for="job_role" class="form-label">Job Role</label>
                                <input type="number" class="form-input" name="job_role" id="job_role" required>
                            </div>

                            <div class="col-md-6">
                                <label for="bc-price" class="form-label">Monthly Salary</label>
                                <input type="number" class="form-input" name="salary" id="salary" min="0" required>
                            </div>

                            <div class="col-md-6">
                                <label for="bc-price" class="form-label">Profile Pic</label>
                                <input type="file" class="form-input" name="dp_src" id="dp_src" required>
                            </div>

                        </div>
                        <div class="form-btn">
                            <button type="submit">Add New</button>
                        </div>

                    </form>
                </div>
            </div>
        </div>

        <div class="row mt-4 mb-2" id="update-form" style="display: none;">
            <div class="card" style="width: 100%;">
                <div class="card-body">
                    <form id="emp-update" enctype="multipart/form-data">
                        <div class="form-grid">

                            <input type="hidden" name="action" value="update">
                            <input type="hidden" name="emp_id" id="update_id">


                            <div class="col-md-6">
                                <label for="emp-name" class="form-label">Employee Name</label>
                                <input type="text" class="form-input" name="emp_name" id="update_emp_name" required>

                            </div>

                            <div class="col-md-6">
                                <label for="address" class="form-label">Address</label>
                                <input type="text" class="form-input" name="address" id="update_address" required>
                            </div>

                            <div class="col-md-6">
                                <label for="birthday" class="form-label">Birthday</label>
                                <input type="date" class="form-input" name="birthday" id="update_birthday" required>
                            </div>

                            <div class="col-md-6">
                                <label for="email" class="form-label">Email</label>
                                <input type="email" class="form-input" name="email" id="update_email" required>
                            </div>

                            <div class="col-md-6">
                                <label for="phone_number" class="form-label">Phone Number</label>
                                <input type="text" class="form-input" name="phone_number" id="update_phone_number"
                                    pattern="[0-9]{10,10}" required>
                            </div>

                            <div class="col-md-6">
                                <label for="dep_id" class="form-label">Department</label>
                                <input type="number" class="form-input" name="dep_id" id="update_dep_id"min="0" required>
                            </div>

                            <div class="col-md-6">
                                <label for="job_role" class="form-label">Job Role</label>
                                <input type="number" class="form-input" name="job_role" id="update_job_role" min="0"required>
                            </div>

                            <div class="col-md-6">
                                <label for="bc-price" class="form-label">Monthly Salary</label>
                                <input type="number" class="form-input" name="salary" id="update_salary" min="0"
                                    required>
                            </div>

                            <div class="col-md-6">
                                <label for="bc-price" class="form-label">Profile Pic</label>
                                <input type="file" class="form-input" name="dp_src" id="update_dp_src">
                            </div>


                        </div>
                        <div class="form-btn">
                            <button type="submit" class="form-btn mt-0">Update</button>
                            <button type="button" class="form-btn mt-0" onclick="removeUpdate()"
                                style="background: rgb(212, 212, 212); color: rgb(0, 0, 0); margin-left: 0.25rem;">Cancel</button>
                        </div>

                    </form>
                </div>
            </div>
        </div>

        <c:forEach var="employee" items="${employees}">
            <div class="row mt-2" id="">
                <div class="card" style="width: 100%;">
                    <div class="card-body p-r">
                        <div class="action">
                            <button class="update-btn emp-update-btn"><i class="fa-solid fa-pen"></i></button>
                            <button class="delete-btn" onclick="deleteEmployee(${employee.emp_id})"><i
                                    class="fa-solid fa-trash"></i></button>
                        </div>
                        <div class="emp-box">
                            <div class="profile">
                                <img src="${employee.dp_src}" alt="">
                            </div>
                            <div class="info">
                                <form>
                                    <div class="form-grid">

                                        <div class="col-md-6">
                                            <label for="emp-name" class="form-label">Employee Name</label>
                                            <input type="hidden" class="form-input" name="emp_id" id="emp_id"
                                                value="${employee.emp_id}" readonly>
                                            <input type="text" class="form-input" name="emp_name" id="emp_name"
                                                value="${employee.emp_name}" readonly>
                                        </div>

                                        <div class="col-md-6">
                                            <label for="address" class="form-label">Address</label>
                                            <input type="text" class="form-input" name="address" id="address"
                                                value="${employee.address}" readonly>
                                        </div>

                                        <div class="col-md-6">
                                            <label for="birthday" class="form-label">Birthday</label>
                                            <input type="date" class="form-input" name="birthday" id="birthday"
                                                value="${employee.dob}" readonly>
                                        </div>

                                        <div class="col-md-6">
                                            <label for="email" class="form-label">Email</label>
                                            <input type="email" class="form-input" name="email" id="email"
                                                value="${employee.email}" readonly>
                                        </div>

                                        <div class="col-md-6">
                                            <label for="phone_number" class="form-label">Phone Number</label>
                                            <input type="text" class="form-input" name="phone_number" id="phone_number"
                                                value="${employee.mobile}" readonly>
                                        </div>

                                        <div class="col-md-6">
                                            <label for="dep_id" class="form-label">Department</label>
                                            <input type="number" class="form-input" name="dep_id" id="dep_id"
                                                value="${employee.dep_id}" readonly>
                                        </div>

                                        <div class="col-md-6">
                                            <label for="job_role" class="form-label">Job Role</label>
                                            <input type="number" class="form-input" name="job_role" id="job_role"
                                                value="${employee.job_id}" readonly>
                                        </div>

                                        <div class="col-md-6">
                                            <label for="job_role" class="form-label">Monthly Salary</label>
                                            <input type="number" class="form-input" name="salary" id="salary"
                                                value="${employee.salary}" readonly>
                                        </div>

                                    </div>
                                </form>
                            </div>
                        </div>

                    </div>
                </div>
            </div>

        </c:forEach>


    </div>

    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/script.js"></script>

    <script type="text/javascript">

        function removeUpdate() {
            document.getElementById("update-form").style.display = "none";
            document.getElementById("add-form").style.display = "block";
        }

        var empUpdateButtons = document.querySelectorAll('.emp-update-btn');


        empUpdateButtons.forEach(function (button) {
            button.addEventListener('click', function () {
                window.scrollTo(0, 0);
                document.getElementById("update-form").style.display = "block";
                document.getElementById("add-form").style.display = "none";

                var card = button.closest('.card');

                // Get input fields within the card
                var empId = card.querySelector('#emp_id').value;
                var empName = card.querySelector('#emp_name').value;
                var empAddress = card.querySelector('#address').value;
                var empBirthday = card.querySelector('#birthday').value;
                var empEmail = card.querySelector('#email').value;
                var empNumber = card.querySelector('#phone_number').value;
                var empDepId = card.querySelector('#dep_id').value;
                var empJobId = card.querySelector('#job_role').value;
                var empSalary = card.querySelector('#salary').value;

                var updateForm = document.getElementById("update-form");

                updateForm.querySelector('#update_id').value = empId;
                updateForm.querySelector('#update_emp_name').value = empName;
                updateForm.querySelector('#update_address').value = empAddress;
                updateForm.querySelector('#update_birthday').value = empBirthday;
                updateForm.querySelector('#update_email').value = empEmail;
                updateForm.querySelector('#update_phone_number').value = empNumber;
                updateForm.querySelector('#update_dep_id').value = empDepId;
                updateForm.querySelector('#update_job_role').value = empJobId;
                updateForm.querySelector('#update_salary').value = empSalary;

            });
        });

        function deleteEmployee(id) {
            confPopup("Are you sure?", "Do you really want to delete? This process can't be undo.", function car() {
                var formData = {
                    action: 'delete',
                    id: id
                };

                $.ajax({
                    url: 'employee', // URL of the servlet
                    type: 'POST',
                    data: formData, // Send form data to the server
                    success: function (response) {
                        // Handle success - you can show a success message or redirect
                        infoPopup("Succes!", "Employee deleting successful.");
                        console.log(response);
                    },
                    error: function (xhr, status, error) {
                        // Handle error - show an error message
                        infoPopup("Error!", "Employee deleting failed! Please try again.");
                        console.log(xhr.responseText);
                    }
                });
            });
        }


        $(document).ready(function () {


            $('#add-emp').on('submit', function (event) {
                event.preventDefault();

                // Gather form data
                var formData = new FormData(this);

                // Send an AJAX request
                $.ajax({
                    url: 'employee', // Servlet URL
                    type: 'POST',
                    data: formData,
                    processData: false,  // Important: Prevent jQuery from converting the data
                    contentType: false,
                    success: function (response) {
                        // Handle success - you can show a success message or redirect
                        infoPopup("Succes!", "Employee adding successful.");
                        console.log(response);
                    },
                    error: function (xhr, status, error) {
                        // Handle error - show an error message
                        infoPopup("Error!", "Employee adding failed! Please try again.");
                        console.log(xhr.responseText);
                    }
                });
            });


            $('#emp-update').on('submit', function (event) {
                event.preventDefault();

                // Gather form data
                var formData = new FormData(this);

                // Send an AJAX request
                $.ajax({
                    url: 'employee', // Servlet URL
                    type: 'POST',
                    data: formData,
                    processData: false,  // Important: Prevent jQuery from converting the data
                    contentType: false,
                    success: function (response) {
                        // Handle success - you can show a success message or redirect
                        infoPopup("Succes!", "Employee updating successful.");
                        console.log(response);
                    },
                    error: function (xhr, status, error) {
                        // Handle error - show an error message
                        infoPopup("Error!", "Employee updating failed! Please try again.");
                        console.log(xhr.responseText);
                    }
                });
            });

        });

    </script>

</body>

</html> 