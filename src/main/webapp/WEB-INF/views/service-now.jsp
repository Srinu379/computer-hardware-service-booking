<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>



<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Complaints Dashboard</title>
    <link href="https://fonts.googleapis.com/css2?family=Roboto:wght@300;400;500&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.3/css/all.min.css">
    <link rel="stylesheet" href="<c:url value='/resources/css/service-now.css' />">
</head>
<body>
    <div class="container">
        <h1><i class="fas fa-clipboard-list"></i> My Complaints Dashboard</h1>

        <div class="complaints-grid">
           <c:if test="${not empty userServiceDetails}" >
            <c:forEach items="${userServiceDetails}" var="user">
                <div class="complaint-card">
                    <i class="fas fa-tools complaint-icon"></i>
                    <h2>Issue : <c:out value="${user.issue}"/></h2>
                    <p>Description : <c:out value="${user.description}"/></p>
                    <p>
                        <span class="status status-${user.status.toLowerCase()}">Status : <c:out value="${user.status}"/></span>
                    </p>
                    <p class="date">
                        <i class="far fa-calendar-alt"></i>
                        Registered time : <c:out value="${user.createdAt}"/>
                    </p>
                </div>
            </c:forEach>
            </c:if>
            <c:if test="${empty userServiceDetails}" >
            	<h2 align="center">No Complaints</h2>
            </c:if>
        </div>
    </div>
</body>
</html>