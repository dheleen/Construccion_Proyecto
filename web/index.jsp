<%-- 
    Document   : index
    Created on : 5 feb. 2026, 06:31:23
    Author     : dhaca
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page session="true"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Foro - Inicio</title>
</head>
<body>

<h1>Bienvenido al Foro</h1>

<%
    Object usuario = session.getAttribute("usuario");
%>

<% if (usuario == null) { %>
    <p>No has iniciado sesión.</p>
    <a href="login.jsp">Iniciar sesión</a><br><br>
    <a href="registro.jsp">Registrarse</a>
<% } else { %>
    <p>Hola, <strong><%= ((modelo.Usuario)usuario).getNombre() %></strong></p>
    <a href="foro">Ir al foro</a><br><br>
    <a href="logout">Cerrar sesión</a>
<% } %>

</body>
</html>
