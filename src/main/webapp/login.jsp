<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>
	<meta charset="UTF-8">
    <title>Login</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
	<style>
    .login-container {
        width: 100%;
        height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
    }

    .login-form {
        background: #fff;
        padding: 40px;
        max-width: 400px;
        font-size: 15px;
        border-radius: 4px;
        box-shadow: rgba(100, 100, 111, 0.2) 0px 7px 29px 0px;
    }

    .login-form h3 {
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

    .error-box {
        background: #ff1100;
        padding: 10px;
        font-size: 14px;
        color: #fff;
        border-radius: 4px;
        text-align: center;
    }
	</style>
</head>

<body class="bg-2">

    <div class="login-container">

        <div class="login-form">

            <form action="login" method="post">

                <div class="mb-1">
                    <h3>Login</h3>
                </div>

                <% String error=request.getParameter("error"); if (error !=null) { %>
                    <p style="color:red;padding-bottom: 7px;">
                        <%= error %>
                    </p>
                <% } %>

                <div class="mb-1">
                    <label for="useremail">User Email</label>
                    <input type="email" class="form-input" name="username" required>
                </div>

                <div class="mb-1">
                    <label for="password">Password</label>
                    <input type="password" class="form-input" id="password" name="password" required>
                </div>

                <div class="mb-1 d-flex justify-content-between">

                    <div class="bd-highlight">
                        <input class="" type="checkbox" id="gridCheck">
                        <label class="form-check-label" for="gridCheck">Remember me</label>
                    </div>

                    <div class="bd-highlight">
                        <span class="ml-auto"><a href="" class="forgot-pass">ForgotPassword</a></span>
                    </div>

                </div>

                <div class="mb-1">
                    <input type="submit" value="Log In" name="login" class="btn-login">
                </div>

                <div class="mb-1">
                    <p>Don't have an account?
                        <a href="register" style="color: #393f81;">Register here</a>
                    </p>
                </div>

            </form>

        </div>

    </div>

</body>

</html>