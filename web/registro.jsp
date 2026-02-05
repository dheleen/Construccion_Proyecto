<%-- 
    Document   : registro
    Created on : 5 feb. 2026, 06:31:51
    Author     : dhaca
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registro</title>
</head>
<body>

<h2>Registro de Usuario</h2>

<%
    String error = request.getParameter("error");
    if ("1".equals(error)) {
%>
    <p style="color:red;">Error al registrar usuario. Intente nuevamente.</p>
<% } %>

<form action="registro" method="post">
    <label>Nombre:</label><br>
    <input type="text" name="nombre" required><br><br>

    <label>Email:</label><br>
    <input type="email" name="email" required><br><br>

    <label>Contraseña:</label><br>
    <input type="password" name="password" required><br><br>

    <button type="submit">Registrarse</button>
</form>

<br>
<a href="index.jsp">Volver al inicio</a>

</body>
</html>
