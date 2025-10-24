<%--
  Created by IntelliJ IDEA.
  User: Usuario
  Date: 17/10/2025
  Time: 10:57
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1" isELIgnored="false"
         errorPage="Error.jsp"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
<head>
    <title>Modificar</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/resources/modificar.css"/>

</head>
<body>
<a href="${pageContext.request.contextPath}/index.jsp" ><button class="volver">Volver</button></a>
    <h1>Modificar</h1>
    <form action="empresa" method="post">
        <input type="hidden" name="opcion" value="buscarModificar">
    <table>
        <tr class="titulos">
            <td>Dni del Empleado a modificar</td>
            <td><input type="text" name="dniAModificar"/></td>
        </tr>
    </table>
        <button type="submit" value="Buscar">Buscar</button>
    </form>
    <c:if test="${empleadoDevuelto != null}">
        <form method="post" action="empresa">
            <input type="hidden" name="opcion" value="modificar">
            <input type="hidden" name="dni" value="${empleadoDevuelto.dni}">
        <table>
            <tr>
                <td class="titulos">Nombre</td>
                <td><input type="text" name="nombreIntroducido" placeholder="${empleadoDevuelto.nombre}"/></td>
            </tr>
            <tr>
                <td class="titulos">Sexo</td>
                <td><input type="text" name="sexoIntroducido" placeholder="${empleadoDevuelto.sexo}"/></td>
            </tr>
            <tr>
                <td class="titulos">Año</td>
                <td><input type="text" name="anyoIntroducido" placeholder="${empleadoDevuelto.anyos}"/></td>
            </tr>
            <tr>
                <td class="titulos">Categoria</td>
                <td><input type="text" name="categoriaIntroducido" placeholder="${empleadoDevuelto.categoria}"/></td>
            </tr>
        </table>
        <button type="submit" value="Modificar">Modificar</button>
        </form>
    </c:if>
</body>
</html>
