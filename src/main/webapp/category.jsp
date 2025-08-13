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

        .card {
            padding: 1rem;
        }

        .form-grid-1 {
            margin-bottom: 0;
            text-align: left;
        }

        .item {
            display: flex;
            justify-content: space-between;
            padding: 0;
            align-items: center;
        }

        .card-grid-2 {
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 2rem;
            margin-top: 4rem;
        }

        .form-btn {
            border: none;
            padding: 15px 50px !important;
            background: #1c255b;
            color: #fff;
            border-radius: 4px;
            font-size: 15px;
            width: fit-content !important;
        }

        .item .action button {
            padding-left: 15px;
            border: none;
            background: none;
            font-size: 15px;
            cursor: pointer;
        }

        .item input {
            outline: none;
            border: none;
            font-size: medium;
        }

        .item-id {
            width: 10%;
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
        <div class="card-grid-2">

            <div class="card" id="dep-add-form" style="display:block">
                <div class="card-info">
                    <form id="add-dep" method="post">
                        <div class="form-grid-1" style="width: 100%;">
                            <input type="hidden" name="action" value="dep_create">
                            <div class="col-md-6">
                                <label for="emp-name" class="form-label">Department Name</label>
                                <input type="text" class="form-input" name="name" minlength="2" maxlength="15" required>
                            </div>
                            <button type="submit" class="form-btn">Add New</button>
                        </div>
                    </form>
                </div>
            </div>

            <div class="card" id="dep-update-form" style="display:none">
                <div class="card-info">
                    <form id="update-dep" method="post">
                        <div class="form-grid-1" style="width: 100%;">
                            <input type="hidden" name="action" value="dep_update">
                            <input type="hidden" name="dep_id" id="updateDepId">
                            <div class="col-md-6">
                                <label for="emp-name" class="form-label">Department Name</label>
                                <input type="text" class="form-input" name="name" id="updateDepName" minlength="2"
                                    maxlength="15" required>
                            </div>
                            <button type="submit" class="form-btn">Update</button>
                            <Button type="button" class="form-btn" onclick="removeUpdate()"
                                style="background: rgb(212, 212, 212); color: rgb(0, 0, 0); margin-left: 0.25rem;">Cancel</Button>
                        </div>
                    </form>
                </div>
            </div>

            <div class="card" id="job-add-form" style="display:block">
                <div class="card-info">
                    <form id="add-role" method="post">
                        <div class="form-grid-1" style="width: 100%;">
                            <input type="hidden" name="action" value="job_create">
                            <div class="col-md-6">
                                <label for="emp-name" class="form-label">JobRole Name</label>
                                <input type="text" class="form-input" name="name"  minlength="2" maxlength="15" required>
                            </div>
                            <button type="submit" class="form-btn">Add New</button>
                        </div>
                    </form>
                </div>
            </div>

            <div class="card" id="job-update-form" style="display:none">
                <div class="card-info">
                    <form id="update-role" method="post">
                        <div class="form-grid-1" style="width: 100%;">
                            <input type="hidden" name="action" value="job_update">
                            <input type="hidden" name="job_id" id="updateJobId">
                            <div class="col-md-6">
                                <label for="emp-name" class="form-label">JobRole Name</label>
                                <input type="text" class="form-input" name="name" id="updateJobName" minlength="2"
                                    maxlength="15" required>
                            </div>
                            <button type="submit" class="form-btn">Update</button>
                            <Button type="button" class="form-btn" onclick="removeUpdate()"
                                style="background: rgb(212, 212, 212); color: rgb(0, 0, 0); margin-left: 0.25rem;">Cancel</Button>
                        </div>
                    </form>
                </div>
            </div>

        </div>

        <div class="card-grid-2">

            <div class="form-grid-1">
                <c:forEach var="department" items="${departments}">
                    <div class="card mb-1">
                        <div class="item">
                            <input type="text" class="item-id" id="depId" value="${department.dep_id}" readonly />
                            <input type="text" class="item-name" id="depName" value="${department.dep_name}" readonly />
                            <div class="action">
                                <button class="update-btn dep-update-btn"><i class="fa-solid fa-pen"></i></button>
                                <button class="delete-btn" onclick="deletedep(${department.dep_id});"><i
                                        class="fa-solid fa-trash"></i></button>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>

            <div class="form-grid-1">
                <c:forEach var="jobrole" items="${jobroles}">
                    <div class="card mb-1">
                        <div class="item">
                            <input type="text" class="item-id" id="jobId" value="${jobrole.job_id}" readonly>
                            <input type="text" class="item-name" id="jobName" value="${jobrole.job_name}" readonly>
                            <div class="action">
                                <button class="update-btn job-update-btn"><i class="fa-solid fa-pen"></i></button>
                                <button class="delete-btn" onclick="deletejob(${jobrole.job_id});"><i
                                        class="fa-solid fa-trash"></i></button>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>

        </div>
    </div>


    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/script.js"></script>

    <script type="text/javascript">

        var depUpdateButtons = document.querySelectorAll('.dep-update-btn');
        var jobUpdateButtons = document.querySelectorAll('.job-update-btn');

        var depUpdateForm = document.getElementById("update-dep");
        var jobUpdateForm = document.getElementById("update-role");


        function removeUpdate() {
            document.getElementById("dep-update-form").style.display = "none";
            document.getElementById("dep-add-form").style.display = "block";
            document.getElementById("job-update-form").style.display = "none";
            document.getElementById("job-add-form").style.display = "block";
        }

        depUpdateButtons.forEach(function (button) {
            button.addEventListener('click', function () {
                window.scrollTo(0, 0);
                var updateForm = document.getElementById("dep-update-form");
                var adddForm = document.getElementById("dep-add-form");
                updateForm.style.display = "block";
                adddForm.style.display = "none";

                var card = button.closest('.card');

                // Get input fields within the card
                var depId = card.querySelector('#depId').value;
                var depName = card.querySelector('#depName').value;

                depUpdateForm.querySelector('#updateDepId').value = depId;
                depUpdateForm.querySelector('#updateDepName').value = depName;

            });
        });

        jobUpdateButtons.forEach(function (button) {
            button.addEventListener('click', function () {
                window.scrollTo(0, 0);
                var updateForm = document.getElementById("job-update-form");
                var adddForm = document.getElementById("job-add-form");
                updateForm.style.display = "block";
                adddForm.style.display = "none";

                var card = button.closest('.card');

                // Get input fields within the card
                var jobId = card.querySelector('#jobId').value;
                var jobName = card.querySelector('#jobName').value;

                jobUpdateForm.querySelector('#updateJobId').value = jobId;
                jobUpdateForm.querySelector('#updateJobName').value = jobName;

            });
        });

        function deletedep(id) {
            confPopup("Are you sure?", "Do you really want to delete? This process can't be undo.", function car() {
                var formData = {
                    action: 'dep_delete',
                    dep_id: id
                };

                $.ajax({
                    url: 'category', // URL of the servlet
                    type: 'POST',
                    data: formData, // Send form data to the server
                    success: function (response) {
                        // Handle success - you can show a success message or redirect
                        infoPopup("Succes!", "Department deleting successful.");
                        console.log(response);
                    },
                    error: function (xhr, status, error) {
                        // Handle error - show an error message
                        infoPopup("Error!", "Department deleting failed! Please try again.");
                        console.log(xhr.responseText);
                    }
                });
            });
        }

        function deletejob(id) {
            confPopup("Are you sure?", "Do you really want to delete? This process can't be undo.", function car() {
                var formData = {
                    action: 'job_delete',
                    job_id: id
                };

                $.ajax({
                    url: 'category', // URL of the servlet
                    type: 'POST',
                    data: formData, // Send form data to the server
                    success: function (response) {
                        // Handle success - you can show a success message or redirect
                        infoPopup("Succes!", "Job role deleting successful.");
                        console.log(response);
                    },
                    error: function (xhr, status, error) {
                        // Handle error - show an error message
                        infoPopup("Error!", "Job role deleting failed! Please try again.");
                        console.log(xhr.responseText);
                    }
                });
            });
        }


        $(document).ready(function () {

            $('#add-dep').on('submit', function (event) {
                event.preventDefault();

                // Gather form data
                var formData = new FormData(this);

                // Send an AJAX request
                $.ajax({
                    url: 'category', // URL of the servlet
                    type: 'POST',
                    data: formData, // Send form data to the server
                    processData: false, // Prevent jQuery from processing the data
                    contentType: false, // Prevent jQuery from setting contentType
                    success: function (response) {
                        // Handle success - you can show a success message or redirect
                        infoPopup("Succes!", "Department adding successful.");
                        console.log(response);
                    },
                    error: function (xhr, status, error) {
                        // Handle error - show an error message
                        infoPopup("Error!", "Department adding failed! Please try again.");
                        console.log(xhr.responseText);
                    }
                });
            });

            $('#add-role').on('submit', function (event) {
                event.preventDefault();

                // Gather form data
                var formData = new FormData(this);

                // Send an AJAX request
                $.ajax({
                    url: 'category', // URL of the servlet
                    type: 'POST',
                    data: formData, // Send form data to the server
                    processData: false, // Prevent jQuery from processing the data
                    contentType: false, // Prevent jQuery from setting contentType
                    success: function (response) {
                        // Handle success - you can show a success message or redirect
                        infoPopup("Succes!", "Job role adding successful.");
                        console.log(response);
                    },
                    error: function (xhr, status, error) {
                        // Handle error - show an error message
                        infoPopup("Error!", "Job role adding failed! Please try again.");
                        console.log(xhr.responseText);
                    }
                });
            });

            $('#update-dep').on('submit', function (event) {
                event.preventDefault();

                // Gather form data
                var formData = new FormData(this);

                // Send an AJAX request
                $.ajax({
                    url: 'category', // URL of the servlet
                    type: 'POST',
                    data: formData, // Send form data to the server
                    processData: false, // Prevent jQuery from processing the data
                    contentType: false, // Prevent jQuery from setting contentType
                    success: function (response) {
                        // Handle success - you can show a success message or redirect
                        infoPopup("Succes!", "Department Updating successful.");
                        console.log(response);
                    },
                    error: function (xhr, status, error) {
                        // Handle error - show an error message
                        infoPopup("Error!", "Department Updating failed! Please try again.");
                        console.log(xhr.responseText);
                    }
                });

            });

            $('#update-role').on('submit', function (event) {
                event.preventDefault();

                // Gather form data
                var formData = new FormData(this);

                // Send an AJAX request
                $.ajax({
                    url: 'category', // URL of the servlet
                    type: 'POST',
                    data: formData, // Send form data to the server
                    processData: false, // Prevent jQuery from processing the data
                    contentType: false, // Prevent jQuery from setting contentType
                    success: function (response) {
                        // Handle success - you can show a success message or redirect
                        infoPopup("Succes!", "Job role Updating successful.");
                        console.log(response);
                    },
                    error: function (xhr, status, error) {
                        // Handle error - show an error message
                        infoPopup("Error!", "Job role Updating failed! Please try again.");
                        console.log(xhr.responseText);
                    }
                });

            });

        });

    </script>

</body>

</html>