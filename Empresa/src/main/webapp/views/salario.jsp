<%--
  Created by IntelliJ IDEA.
  User: Usuario
  Date: 17/10/2025
  Time: 10:56
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1" isELIgnored="false"
         errorPage="Error.jsp"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
<head>
    <title>Salario</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/resources/salario.css"/>
</head>
<body>
<a href="${pageContext.request.contextPath}/index.jsp" ><button class="volver">Volver</button></a>
    <form action="empresa" method="post">
        <input type="hidden" name="opcion" value="buscar">
        <h1>Mostrar Salario</h1>
        <table>
            <tr>
                <td class="titulos">Dni del empleado a buscar</td>
                <td><input type="text" name="dniBuscado" size="15"></td>
            </tr>
        </table>
        <button type="submit" value="Buscar">Buscar</button>
    </form>
        <c:if test="${sueldoEmpleado != null}">
        <h3>El empleado con dni: <c:out value="${dni}"/>  ,tiene un sueldo de: <c:out value="${sueldoEmpleado}"/></h3>
        </c:if>

</body>
</html>
