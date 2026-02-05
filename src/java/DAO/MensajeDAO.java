/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionBD;
import modelo.Mensaje;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MensajeDAO {

    // Publicar mensaje o respuesta
    public boolean publicar(Mensaje mensaje) {
        String sql = """
            INSERT INTO mensaje (contenido, id_usuario, id_mensaje_padre)
            VALUES (?, ?, ?)
        """;

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, mensaje.getContenido());
            ps.setInt(2, mensaje.getIdUsuario());

            if (mensaje.getIdMensajePadre() == null) {
                ps.setNull(3, java.sql.Types.INTEGER);
            } else {
                ps.setInt(3, mensaje.getIdMensajePadre());
            }

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Listar mensajes principales (no respuestas)
    public List<Mensaje> listarPrincipales() {
        List<Mensaje> lista = new ArrayList<>();
        String sql = """
            SELECT * FROM mensaje
            WHERE id_mensaje_padre IS NULL
            ORDER BY fecha DESC
        """;

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Mensaje m = new Mensaje();
                m.setId(rs.getInt("id"));
                m.setContenido(rs.getString("contenido"));
                m.setFecha(rs.getTimestamp("fecha"));
                m.setIdUsuario(rs.getInt("id_usuario"));
                lista.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Listar respuestas de un mensaje
    public List<Mensaje> listarRespuestas(int idMensajePadre) {
        List<Mensaje> lista = new ArrayList<>();
        String sql = """
            SELECT * FROM mensaje
            WHERE id_mensaje_padre = ?
            ORDER BY fecha ASC
        """;

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idMensajePadre);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Mensaje m = new Mensaje();
                m.setId(rs.getInt("id"));
                m.setContenido(rs.getString("contenido"));
                m.setFecha(rs.getTimestamp("fecha"));
                m.setIdUsuario(rs.getInt("id_usuario"));
                m.setIdMensajePadre(idMensajePadre);
                lista.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}
