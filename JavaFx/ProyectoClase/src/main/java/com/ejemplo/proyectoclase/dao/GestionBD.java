package com.ejemplo.proyectoclase.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.ejemplo.proyectoclase.model.NotaTabla;

public class GestionBD {

    // Método para obtener los cargos
    public static List<String> obtenerCargos() {
        List<String> cargos = new ArrayList<>();
        String sql = "SELECT cargo FROM cargos";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                cargos.add(rs.getString("cargo"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return cargos;
    }

    public int comprobarUsuario(String usuario, String pass) {
        String sql = "SELECT cargo FROM usuarios WHERE usuario=? AND contrasenia=?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("cargo"); // devuelve 1 o 2
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1; // usuario no encontrado
    }

    public static int obtenerIdUsuario(String usuario) {
        int id = -1;
        try (Connection con = ConexionBD.getConnection()) {

            String sql = "SELECT id FROM usuarios WHERE usuario=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, usuario);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) id = rs.getInt("id");

        } catch (Exception e) { e.printStackTrace(); }
        return id;
    }

    public static List<String> obtenerAsignaturasProfesor(int idProfesor){
        List<String> lista = new ArrayList<>();

        try(Connection con = ConexionBD.getConnection()){
            String sql = """
            SELECT m.nombre
            FROM materias m
            JOIN profesor_materia pm ON pm.materia_id=m.id
            WHERE pm.profesor_id=?""";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,idProfesor);
            ResultSet rs = ps.executeQuery();

            while(rs.next())
                lista.add(rs.getString("nombre"));

        }catch(Exception e){ e.printStackTrace(); }

        return lista;
    }

    public static List<String> obtenerAlumnosDeMateria(String materia){
        List<String> lista = new ArrayList<>();

        try(Connection con = ConexionBD.getConnection()){
            String sql = """
        SELECT u.usuario
        FROM usuarios u
        JOIN alumno_materia am ON am.alumno_id=u.id
        JOIN materias m ON m.id=am.materia_id
        WHERE m.nombre=?""";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, materia);

            ResultSet rs = ps.executeQuery();
            while(rs.next())
                lista.add(rs.getString("usuario"));

        }catch(Exception e){ e.printStackTrace(); }

        return lista;
    }

    public static List<String> obtenerAsignaturasAlumno(int idAlumno) {

        List<String> lista = new ArrayList<>();

        try (Connection con = ConexionBD.getConnection()) {

            String sql = """
        SELECT m.nombre
        FROM materias m
        JOIN alumno_materia am ON am.materia_id = m.id
        WHERE am.alumno_id = ?
        """;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idAlumno);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(rs.getString("nombre"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public static List<NotaTabla> obtenerNotasAlumno(int idAlumno) {

        List<NotaTabla> lista = new ArrayList<>();

        try (Connection con = ConexionBD.getConnection()) {

            String sql = """
        SELECT m.nombre, n.nota
        FROM notas n
        JOIN materias m ON m.id = n.materia_id
        WHERE n.alumno_id = ?
        """;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idAlumno);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(new NotaTabla(
                        rs.getString("nombre"),
                        "",              // alumno no hace falta aquí
                        rs.getDouble("nota")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public static List<NotaTabla> obtenerNotasAsignatura(String asignatura){
        List<NotaTabla> lista = new ArrayList<>();

        try(Connection con = ConexionBD.getConnection()){
            String sql = """
        SELECT m.nombre,u.usuario,n.nota
        FROM notas n
        JOIN usuarios u ON u.id=n.alumno_id
        JOIN materias m ON m.id=n.materia_id
        WHERE m.nombre=?""";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,asignatura);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                lista.add(new NotaTabla(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getDouble(3)
                ));
            }

        }catch(Exception e){ e.printStackTrace(); }

        return lista;
    }

    public static List<NotaTabla> obtenerNotaAlumno(String asignatura,String alumno){
        List<NotaTabla> lista = new ArrayList<>();

        try(Connection con = ConexionBD.getConnection()){
            String sql = """
        SELECT m.nombre,u.usuario,n.nota
        FROM notas n
        JOIN usuarios u ON u.id=n.alumno_id
        JOIN materias m ON m.id=n.materia_id
        WHERE m.nombre=? AND u.usuario=?""";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,asignatura);
            ps.setString(2,alumno);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                lista.add(new NotaTabla(rs.getString(1),rs.getString(2),rs.getDouble(3)));
            }

        }catch(Exception e){ e.printStackTrace(); }

        return lista;
    }

    public static void actualizarNota(String asignatura,String alumno,double nota){

        try(Connection con = ConexionBD.getConnection()){
            String sql = """
        UPDATE notas SET nota=?
        WHERE alumno_id=(SELECT id FROM usuarios WHERE usuario=?)
        AND materia_id=(SELECT id FROM materias WHERE nombre=?)""";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1,nota);
            ps.setString(2,alumno);
            ps.setString(3,asignatura);
            ps.executeUpdate();

        }catch(Exception e){ e.printStackTrace(); }
    }

}