<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: Usuario
  Date: 24/10/2025
  Time: 11:13
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isErrorPage="true" %>
<html>
<head>
    <title>Error</title>
</head>
<body>
    <h1>Algún problema ha ocurrido. Lo sentimos</h1>
    <img src="${pageContext.request.contextPath}/resources/img/5741824.png">
    <c:if test="${error}">
        <p><c:out value="${error}"></c:out></p>
    </c:if>
    <a href="${pageContext.request.contextPath}/index.jsp" ><button>Volver</button></a>
</body>
</html>
