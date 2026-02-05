/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import dao.UsuarioDAO;
import modelo.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/registro")
public class RegistroServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (nombre == null || email == null || password == null ||
            nombre.isEmpty() || email.isEmpty() || password.isEmpty()) {
            response.sendRedirect("registro.jsp?error=1");
            return;
        }

        Usuario usuario = new Usuario(nombre, email, password);
        UsuarioDAO dao = new UsuarioDAO();

        boolean registrado = dao.registrar(usuario);

        if (registrado) {
            response.sendRedirect("login.jsp");
        } else {
            response.sendRedirect("registro.jsp?error=1");
        }
    }
}
