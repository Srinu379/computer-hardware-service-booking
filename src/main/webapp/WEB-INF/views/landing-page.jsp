<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Computer Hardware Service - Welcome</title>
    <link rel="stylesheet" href="<c:url value='/resources/css/landing-page.css' />">
</head>
<body>
    <div class="container">
        <header>
            <h1>Computer Hardware Service</h1>
            <p>Your one-stop solution for hardware issues</p>
        </header>
        
        <main>
            <section class="auth-options">
                <div class="auth-card">
                    <h2>Customer Login</h2>
                    <p>Demo customer account: demo.user@example.invalid / Demo User / DemoUser!2027</p>
                    <a href="<c:url value='login' />" class="btn btn-primary">Login</a>
                </div>
                
                <div class="auth-card"><h2>Portfolio Demo</h2><p>Uses only fictional records. Enrollment, password changes and email are disabled. Do not enter personal information.</p></div>

                <div class="auth-card">
                    <h2>Computer Engineer Login</h2>
                    <p>Demo engineer account: demo.admin@example.invalid / Demo Engineer / DemoAdmin!2027</p>
                    <a href="<c:url value='login-page' />" class="btn btn-tertiary">Engineer Login</a>
                </div>
            </section>
        </main>
        
        <footer>
            <p>&copy; 2023 Computer Hardware Service. All rights reserved.</p>
        </footer>
    </div>
</body>
</html>