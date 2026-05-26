package org.example.dao;

import org.example.model.publicaciones;
import java.util.List;

public interface publicacionesDAO {

    void insertarPublicacion(publicaciones publicacion);

    publicaciones obtenerPublicacionPorId(int id);
    List<publicaciones> obtenerPublicaciones();
    List<publicaciones> obtenerPublicacionesPorUsuario(int usuarios_id);
    void actualizarPublicacion(publicaciones publicacion);

    void eliminarPublicacion(int id);
}