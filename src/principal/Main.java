package principal;

import controlador.UsuarioController;
import modelo.Usuario;

public class Main {

    public static void main(String[] args) {

        UsuarioController controlador =
                new UsuarioController();

        Usuario usuario = new Usuario();

        usuario.setNombre("Yeny");
        usuario.setApellido("Bermudez");
        usuario.setCorreo("yeny@gmail.com");
        usuario.setPassword("123456");
        usuario.setFotoPerfil("foto.jpg");
        usuario.setEstado("ACTIVO");

        boolean registrado =
                controlador.registrarUsuario(usuario);

        if (registrado) {

            System.out.println(
                    "Usuario registrado correctamente");
        } else {

            System.out.println(
                    "Error al registrar usuario");
        }
    }
}

