<%-- 
    Document   : foro
    Created on : 5 feb. 2026, 06:31:58
    Author     : dhaca
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="modelo.Mensaje"%>
<%@page session="true"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Foro</title>
</head>
<body>

<h1>Foro</h1>

<a href="index.jsp">Inicio</a> |
<a href="logout">Cerrar sesión</a>

<hr>

<h3>Nuevo mensaje</h3>
<form action="foro" method="post">
    <textarea name="contenido" rows="4" cols="50" required></textarea><br><br>
    <button type="submit">Publicar</button>
</form>

<hr>

<h3>Mensajes</h3>

<%
    List<Mensaje> mensajes = (List<Mensaje>) request.getAttribute("mensajes");
    if (mensajes != null) {
        for (Mensaje m : mensajes) {
%>
    <div style="border:1px solid #ccc; padding:10px; margin-bottom:10px;">
        <p><strong>Mensaje:</strong> <%= m.getContenido() %></p>
        <small>Publicado: <%= m.getFecha() %></small>

        <h4>Responder</h4>
        <form action="foro" method="post">
            <input type="hidden" name="id_mensaje_padre" value="<%= m.getId() %>">
            <textarea name="contenido" rows="2" cols="40" required></textarea><br>
            <button type="submit">Responder</button>
        </form>
    </div>
<%
        }
    }
%>

</body>
</html>
