package org.example.dao;

import org.example.model.Usuarios;
import java.util.List;

public interface UsuariosDAO {

    void insertarUsuario(Usuarios usuario);

    Usuarios obtenerUsuarioPorId(int id);
    List<Usuarios> obtenerUsuarios();

    void actualizarUsuario(Usuarios usuario);
    void eliminarUsuario(int id);
}