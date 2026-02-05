/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import dao.MensajeDAO;
import modelo.Mensaje;
import modelo.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/foro")
public class ForoServlet extends HttpServlet {

    private final MensajeDAO mensajeDAO = new MensajeDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Verificar sesión
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        List<Mensaje> mensajes = mensajeDAO.listarPrincipales();
        request.setAttribute("mensajes", mensajes);
        request.getRequestDispatcher("foro.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Usuario usuario = (Usuario) session.getAttribute("usuario");
        String contenido = request.getParameter("contenido");
        String idPadre = request.getParameter("id_mensaje_padre");

        Integer idMensajePadre = null;
        if (idPadre != null && !idPadre.isEmpty()) {
            idMensajePadre = Integer.parseInt(idPadre);
        }

        if (contenido != null && !contenido.trim().isEmpty()) {
            Mensaje mensaje = new Mensaje(contenido, usuario.getId(), idMensajePadre);
            mensajeDAO.publicar(mensaje);
        }

        response.sendRedirect("foro");
    }
}
