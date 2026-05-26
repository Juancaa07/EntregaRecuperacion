package org.example.dao;

import org.example.model.publicaciones;
import org.example.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class publicacionesDAOImpl implements publicacionesDAO {

    @Override
    public void insertarPublicacion(publicaciones publicacion) {

        String sql = "INSERT INTO publicaciones(titulo, cuerpo, usuarios_id) VALUES (?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, publicacion.getTitulo());
            ps.setString(2, publicacion.getCuerpo());
            ps.setInt(3, publicacion.getUsuarios_id());

            ps.executeUpdate();

            System.out.println("Publicacion insertada correctamente");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public publicaciones obtenerPublicacionPorId(int id) {

        String sql = "SELECT * FROM publicaciones WHERE id = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                publicaciones pub = new publicaciones();

                pub.setTitulo(rs.getString("titulo"));
                pub.setCuerpo(rs.getString("cuerpo"));
                pub.setUsuarios_id(rs.getInt("usuarios_id"));

                return pub;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<publicaciones> obtenerPublicaciones() {

        List<publicaciones> lista = new ArrayList<>();

        String sql = "SELECT * FROM publicaciones";

        try (Connection conexion = ConexionBD.obtenerConexion();
             Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                publicaciones pub = new publicaciones();

                pub.setTitulo(rs.getString("titulo"));
                pub.setCuerpo(rs.getString("cuerpo"));
                pub.setUsuarios_id(rs.getInt("usuarios_id"));

                lista.add(pub);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public List<publicaciones> obtenerPublicacionesPorUsuario(int usuarios_id) {

        List<publicaciones> lista = new ArrayList<>();

        String sql = "SELECT * FROM publicaciones WHERE usuarios_id = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, usuarios_id);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                publicaciones pub = new publicaciones();

                pub.setTitulo(rs.getString("titulo"));
                pub.setCuerpo(rs.getString("cuerpo"));
                pub.setUsuarios_id(rs.getInt("usuarios_id"));

                lista.add(pub);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public void actualizarPublicacion(publicaciones publicacion) {

        String sql = "UPDATE publicaciones SET titulo = ?, cuerpo = ?, usuarios_id = ? WHERE id = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, publicacion.getTitulo());
            ps.setString(2, publicacion.getCuerpo());
            ps.setInt(3, publicacion.getUsuarios_id());

            ps.executeUpdate();

            System.out.println("Publicacion actualizada");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminarPublicacion(int id) {

        String sql = "DELETE FROM publicaciones WHERE id = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Publicacion eliminada");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}