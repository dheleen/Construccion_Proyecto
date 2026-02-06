<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="modelo.Usuario"%>
<%@page session="true"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Perfil</title>
    <link rel="stylesheet" href="css/estilos.css">

</head>
<body>

<%
    Usuario usuario = (Usuario) session.getAttribute("usuario");
    if (usuario == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<h2>Perfil de Usuario</h2>

<p><strong>Nombre:</strong> <%= usuario.getNombre() %></p>
<p><strong>Email:</strong> <%= usuario.getEmail() %></p>

<br>
<a href="index.jsp">Inicio</a> |
<a href="foro">Foro</a> |
<a href="logout">Cerrar sesión</a>

</body>
</html>
