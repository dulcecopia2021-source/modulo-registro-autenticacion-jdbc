package controlador;

import dao.UsuarioDAO;
import modelo.Usuario;

public class UsuarioController {

    private UsuarioDAO usuarioDAO;

    public UsuarioController() {

        usuarioDAO = new UsuarioDAO();
    }

    public boolean registrarUsuario(
            Usuario usuario) {

        return usuarioDAO.registrarUsuario(
                usuario);
    }

    public Usuario consultarUsuario(
            String correo) {

        return usuarioDAO
                .consultarUsuarioPorCorreo(
                        correo);
    }

    public boolean actualizarUsuario(
            Usuario usuario) {

        return usuarioDAO
                .actualizarUsuario(
                        usuario);
    }

    public boolean eliminarUsuario(
            int idUsuario) {

        return usuarioDAO
                .eliminarUsuario(
                        idUsuario);
    }

    public Usuario iniciarSesion(
            String correo,
            String password) {

        return usuarioDAO
                .iniciarSesion(
                        correo,
                        password);
    }
}