package org.example;

import org.example.dao.*;
import org.example.model.*;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UsuariosDAO usuariosDAO = new UsuariosDAOImpl();
        publicacionesDAO publicacionesDAO = new publicacionesDAOImpl();

        int opcion;

        do {

            System.out.println(" MENU ");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Ver usuarios");
            System.out.println("3. Buscar usuario");
            System.out.println("4. Crear publicacion");
            System.out.println("5. Ver publicaciones");
            System.out.println("6. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    Usuarios usuario = new Usuarios();

                    System.out.print("Username:");
                    usuario.setUsername(sc.nextLine());
                    System.out.print("Password: ");
                    usuario.setPassword(sc.nextLine());

                    usuariosDAO.insertarUsuario(usuario);

                    break;

                case 2:

                    for (Usuarios u : usuariosDAO.obtenerUsuarios()) {

                        System.out.println("ID: " + u.getId());
                        System.out.println("Username: " + u.getUsername());
                        System.out.println("---------------------");
                    }

                    break;


                case 3:

                    System.out.print("Ingrese ID del usuario: ");
                    int idBuscar = sc.nextInt();

                    Usuarios encontrado =
                            usuariosDAO.obtenerUsuarioPorId(idBuscar);

                    if (encontrado != null) {

                        System.out.println("USUARIO ENCONTRADO");
                        System.out.println("ID: " + encontrado.getId());
                        System.out.println("Username: " + encontrado.getUsername());
                        System.out.println(" PUBLICACIONES: ");

                        List<publicaciones> listaPublicaciones =
                                publicacionesDAO.obtenerPublicacionesPorUsuario(idBuscar);

                        if (listaPublicaciones.isEmpty()) {

                            System.out.println("Este usuario no tiene publicaciones ");

                        } else {

                            for (publicaciones p : listaPublicaciones) {

                                System.out.println("Titulo: " + p.getTitulo());
                                System.out.println("Cuerpo: " + p.getCuerpo());
                                System.out.println("-------------------------");
                            }
                        }
                    } else {

                        System.out.println("Usuario no encontrado");
                    }

                    break;

                case 4:

                    publicaciones pub = new publicaciones();

                    System.out.print("Titulo: ");
                    pub.setTitulo(sc.nextLine());
                    System.out.print("Cuerpo: ");
                    pub.setCuerpo(sc.nextLine());
                    System.out.print("ID del usuario: ");
                    pub.setUsuarios_id(sc.nextInt());

                    publicacionesDAO.insertarPublicacion(pub);

                    break;
                case 5:

                    for (publicaciones p :
                            publicacionesDAO.obtenerPublicaciones()) {

                        System.out.println("Titulo: " + p.getTitulo());
                        System.out.println("Cuerpo: " + p.getCuerpo());
                        System.out.println("Usuario ID: " + p.getUsuarios_id());
                        System.out.println("---------------------");

                    }
                    break;

                case 6:

                    System.out.println("Chao");
                    break;

                default:

                    System.out.println("Opción invalida");
            }

        } while (opcion != 6);

        sc.close();
    }
}