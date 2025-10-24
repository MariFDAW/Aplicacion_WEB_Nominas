<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1" isELIgnored="false"
         errorPage="Error.jsp"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
    <title>Listar Empleados</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/resources/listar.css"/>
</head>
<body>
<a href="${pageContext.request.contextPath}/index.jsp" ><button>Volver</button></a>
<h1>Listar Empleados</h1>
<table >
    <tr class="titulos">
        <td>Nombre</td>
        <td>DNI</td>
        <td>Sexo</td>
        <td>Categoria</td>
        <td>Años</td>
    </tr>
    <c:forEach var="empleado" items="${listaEmpleados}">
        <tr>
            <td><c:out value="${empleado.nombre}"/></td>
            <td><c:out value="${empleado.dni}"/></td>
            <td><c:out value="${empleado.sexo}"/></td>
            <td><c:out value="${empleado.categoria}"/></td>
            <td><c:out value="${empleado.anyos}"/></td>
        </tr>
    </c:forEach>
</table>

</body>
</html>