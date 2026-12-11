package dao;

import conexion.ConexionBD;
import modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    // CREATE
    public boolean registrarUsuario(Usuario usuario) {

        String sql = """
                INSERT INTO usuario
                (
                nombre,
                apellido,
                correo,
                password,
                foto_perfil,
                estado
                )
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try {

            Connection conexion =
                    ConexionBD.conectar();

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellido());
            ps.setString(3, usuario.getCorreo());
            ps.setString(4, usuario.getPassword());
            ps.setString(5, usuario.getFotoPerfil());
            ps.setString(6, usuario.getEstado());

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println(e.getMessage());

            return false;
        }
    }

    // READ
    public Usuario consultarUsuarioPorCorreo(String correo) {

        String sql =
                "SELECT * FROM usuario WHERE correo = ?";

        try {

            Connection conexion =
                    ConexionBD.conectar();

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1, correo);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                Usuario usuario = new Usuario();

                usuario.setIdUsuario(
                        rs.getInt("id_usuario"));

                usuario.setNombre(
                        rs.getString("nombre"));

                usuario.setApellido(
                        rs.getString("apellido"));

                usuario.setCorreo(
                        rs.getString("correo"));

                usuario.setPassword(
                        rs.getString("password"));

                usuario.setFotoPerfil(
                        rs.getString("foto_perfil"));

                usuario.setEstado(
                        rs.getString("estado"));

                return usuario;
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());
        }

        return null;
    }

    // UPDATE
    public boolean actualizarUsuario(Usuario usuario) {

        String sql = """
                UPDATE usuario
                SET nombre = ?,
                    apellido = ?,
                    correo = ?,
                    password = ?,
                    foto_perfil = ?,
                    estado = ?
                WHERE id_usuario = ?
                """;

        try {

            Connection conexion =
                    ConexionBD.conectar();

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellido());
            ps.setString(3, usuario.getCorreo());
            ps.setString(4, usuario.getPassword());
            ps.setString(5, usuario.getFotoPerfil());
            ps.setString(6, usuario.getEstado());
            ps.setInt(7, usuario.getIdUsuario());

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println(e.getMessage());

            return false;
        }
    }

    // DELETE
    public boolean eliminarUsuario(int idUsuario) {

        String sql =
                "DELETE FROM usuario WHERE id_usuario = ?";

        try {

            Connection conexion =
                    ConexionBD.conectar();

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setInt(1, idUsuario);

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println(e.getMessage());
                        return false;
        }
    }

    // LOGIN
    public Usuario iniciarSesion(String correo, String password) {

        String sql = """
                SELECT *
                FROM usuario
                WHERE correo = ?
                AND password = ?
                """;

        try {

            Connection conexion =
                    ConexionBD.conectar();

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1, correo);
            ps.setString(2, password);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                Usuario usuario = new Usuario();

                usuario.setIdUsuario(
                        rs.getInt("id_usuario"));

                usuario.setNombre(
                        rs.getString("nombre"));

                usuario.setApellido(
                        rs.getString("apellido"));

                usuario.setCorreo(
                        rs.getString("correo"));

                usuario.setPassword(
                        rs.getString("password"));

                usuario.setFotoPerfil(
                        rs.getString("foto_perfil"));

                usuario.setEstado(
                        rs.getString("estado"));

                return usuario;
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al iniciar sesión: "
                    + e.getMessage());
        }

        return null;
    }
}

          