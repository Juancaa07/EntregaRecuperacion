package org.example.dao;

import org.example.model.Usuarios;
import org.example.util.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuariosDAOImpl implements UsuariosDAO {
    @Override
    public void insertarUsuario(Usuarios usuario) {

        String sql = "INSERT INTO usuarios(username, password) VALUES (?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, usuario.getUsername());
            ps.setString(2, usuario.getPassword());
            ps.executeUpdate();
            System.out.println("Usuario insertado correctamente ");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Usuarios obtenerUsuarioPorId(int id) {

        String sql = "SELECT * FROM usuarios WHERE id = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Usuarios usuario = new Usuarios();

                usuario.setId(rs.getInt("id"));
                usuario.setUsername(rs.getString("username"));
                usuario.setPassword(rs.getString("password"));

                return usuario;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<Usuarios> obtenerUsuarios() {

        List<Usuarios> listaUsuarios = new ArrayList<>();

        String sql = "SELECT * FROM usuarios";

        try (Connection conexion = ConexionBD.obtenerConexion();
             Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Usuarios usuario = new Usuarios();
                usuario.setId(rs.getInt("id"));
                usuario.setUsername(rs.getString("username"));
                usuario.setPassword(rs.getString("password"));
                listaUsuarios.add(usuario);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return listaUsuarios;
    }
    @Override
    public void actualizarUsuario(Usuarios usuario) {

        String sql = "UPDATE usuarios SET username = ?, password = ? WHERE id = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, usuario.getUsername());
            ps.setString(2, usuario.getPassword());
            ps.setInt(3, usuario.getId());
            ps.executeUpdate();
            System.out.println("Usuario actualizado");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminarUsuario(int id) {

        String sql = "DELETE FROM usuarios WHERE id = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Usuario eliminado ");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
