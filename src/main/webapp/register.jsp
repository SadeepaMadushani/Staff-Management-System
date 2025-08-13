<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
    <title>Register</title>
    <!-- Link the CSS file -->
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
    <style>
        .login-container,
        .register-container {
            width: 100%;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .register-form {
            background: #fff;
            padding: 40px;
            width: 450px;
            max-width: 100%;
            font-size: 15px;
            border-radius: 4px;
            box-shadow: rgba(100, 100, 111, 0.2) 0px 7px 29px 0px;
        }

        .login-form h3,
        .register-form h3 {
            font-size: 28px;
        }

        .login-form p {
            font-size: 15px;
        }

        .form-input {
            width: 100%;
            padding: 14px;
            border: none;
            background: #eee;
            border-radius: 4px;
        }

        .mb-1 {
            margin-bottom: 1rem;
        }

        .ml-0-5 {
            margin-left: 0.5rem;
        }

        .mr-0-5 {
            margin-right: 0.5rem;
        }

        .d-flex {
            display: flex;
        }

        .justify-content-between {
            justify-content: space-between;
        }

        .btn-login {
            width: 100%;
            padding: 15px;
            border: none;
            background: #1c255b;
            color: #fff;
            border-radius: 4px;
        }
    </style>
</head>

<body class="bg-2">

    <div class="register-container">
        <div class="register-form">
            <form id="registerForm" method="post">

                <div class="mb-1">
                    <h3>Register</h3>
                </div>

                <p style="color:red;padding-bottom: 7px;" id="error_msg"></p>

                <div class="mb-1">
                    <label for="email">User Email</label>
                    <input type="email" class="form-input" id="email" name="email" required>
                </div>

                <div class="mb-1">
                    <label for="username">Secret Key</label>
                    <input type="text" class="form-input" id="key" name="key" required>
                </div>

                <div class="mb-1 d-flex justify-content-between">

                    <div class="mb-1 mr-0-5">
                        <label for="password">Password</label>
                        <input type="password" class="form-input" id="password" name="password" required>
                    </div>

                    <div class="mb-1 ml-0-5">
                        <label for="re-password">Re-Password</label>
                        <input type="password" class="form-input" id="repassword" name="re-password" required>
                    </div>

                </div>

                <div class="mb-1">
                    <input type="submit" value="register" name="register" class="btn-login">
                </div>

                <div class="mb-1">
                    <p>Already have account? <a href="login" style="color: #393f81;">Log in</a></p>
                </div>

            </form>
        </div>
    </div>

    <script src="${pageContext.request.contextPath}/js/script.js"></script>
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

    <script type="text/javascript">
        $(document).ready(function () {
            $('#registerForm').on('submit', function (event) {
                event.preventDefault(); // Prevent the form from submitting normally

                // Gather form data
                var formData = {
                    email: $('#email').val(),
                    key: $('#key').val(),
                    password: $('#password').val(),
                    rePassword: $('#repassword').val()
                };

                //validate re-enterd Password
                if (formData.password === formData.rePassword) {
                    // Send an AJAX request
                    $.ajax({
                        url: 'register', // URL of the servlet
                        type: 'POST',
                        data: formData, // Send form data to the server
                        success: function (response) {
                            // Handle success - show a success message 
                            infoPopup(response.status, response.message);
                        },
                        error: function (xhr, status, error) {
                            // Handle error - show an error message
                            infoPopup("Error!", "Registration failed! Please try again.");
                        }
                    });
                } else {
                    document.getElementById("error_msg").textContent = "The re-entered password does not match!";
                }
            });
        });
        
    </script>

</body>

</html>