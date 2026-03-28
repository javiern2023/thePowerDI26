package BaseDatos;

import java.sql.*;
import java.util.ArrayList;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JComboBox;


public class GestionBD {

    private static ConexionBD conexionBD;
    private static Connection conexion;
    private static Statement st;
    private static ResultSet rs;
    
    public GestionBD() {
        conexionBD = new ConexionBD();
    }
    
    // Comprobar usuario
    public boolean buscarUsuario(String usuario, String pass, String cargo) {
    	String sql = "SELECT u.id " +
                "FROM usuarios u " +
                "JOIN cargos c ON u.cargo = c.id " +
                "WHERE u.usuario = ? AND u.contrasenia = ? AND c.cargo = ?";
    	try (Connection conn = conexionBD.conectar()) {
    		PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, usuario);
            stmt.setString(2, pass);
            stmt.setString(3, cargo);
    		ResultSet rs = stmt.executeQuery();
    		return rs.next();
    	} catch (SQLException e) {
    		System.out.println("Error al leer usuarios: " + e.getMessage());
    	}
    	return false;
    }
    
    public int buscarUsuarioId(String usuario, String pass, String cargo) {

        String sql = "SELECT u.id " +
                     "FROM usuarios u " +
                     "JOIN cargos c ON u.cargo = c.id " +
                     "WHERE u.usuario = ? AND u.contrasenia = ? AND c.cargo = ?";

        try (Connection conn = conexionBD.conectar()) {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, usuario);
            stmt.setString(2, pass);
            stmt.setString(3, cargo);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener ID usuario: " + e.getMessage());
        }

        return -1;
    }
    
    public ResultSet devolverUsuarios() {
        String sql = "SELECT * FROM alumno";

        try {
            Connection conn = conexionBD.conectar();  
            Statement st = conn.createStatement();
            return st.executeQuery(sql);             
        } 
        catch (SQLException e) {
            System.out.println("Error al leer alumnos: " + e.getMessage());
            return null;
        }
    }

    
 // ===== Cargar roles desde la tabla cargo =====
    public ArrayList<String> cargarRoles() {
        ArrayList<String> listaCargos = new ArrayList<>();
        String sql = "SELECT cargo FROM cargos";

        try (Connection conn = conexionBD.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                listaCargos.add(rs.getString("cargo"));
            }

        } catch (SQLException e) {
            System.out.println("Error al cargar cargos: " + e.getMessage());
        }

        return listaCargos;
    }

    public boolean insertarUsuario(String usuario, String pass, String cargo) {
    	String sql = "INSERT INTO usuarios (usuario, contrasenia, cargo) VALUES (?, ?, ?)";
    	try (Connection conn = conexionBD.conectar()) {
    		PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, usuario);
            stmt.setString(2, pass);
            stmt.setString(3, cargo);
            stmt.executeUpdate();
    		return true;
    	} catch (SQLException e) {
    		System.out.println("Error al leer los usuarios: " + e.getMessage());
    	}
    	return false;
    }
    
    public ArrayList<String> obtenerMateriasPorAlumno(int alumnoId) {

        ArrayList<String> materias = new ArrayList<>();

        String sql = "SELECT m.nombre " +
                     "FROM materias m " +
                     "JOIN alumno_materia am ON m.id = am.materia_id " +
                     "WHERE am.alumno_id = ?";

        try (Connection conn = conexionBD.conectar()) {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, alumnoId);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                materias.add(rs.getString("nombre"));
            }

        } catch (SQLException e) {
            System.out.println("Error al cargar materias: " + e.getMessage());
        }

        return materias;
    }
    
    public ArrayList<String> obtenerMateriasPorProfesor(int profesorId) {

        ArrayList<String> materias = new ArrayList<>();

        String sql = "SELECT m.nombre " +
                     "FROM materias m " +
                     "JOIN profesor_materia pm ON m.id = pm.materia_id " +
                     "WHERE pm.profesor_id = ?";

        try (Connection conn = conexionBD.conectar()) {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, profesorId);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                materias.add(rs.getString("nombre"));
            }

        } catch (SQLException e) {
            System.out.println("Error al cargar materias del profesor: " + e.getMessage());
        }

        return materias;
    }
    
    public String obtenerCargoUsuario(String usuario, String pass) {

        String sql = "SELECT c.cargo " +
                     "FROM usuarios u " +
                     "JOIN cargos c ON u.cargo = c.id " +
                     "WHERE u.usuario = ? AND u.contrasenia = ?";

        try (Connection conn = conexionBD.conectar()) {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, usuario);
            stmt.setString(2, pass);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getString("cargo"); // ✔ columna correcta
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener cargo: " + e.getMessage());
        }

        return null;
    }

    public ArrayList<String[]> obtenerAlumnosPorMateria(int materiaId) {

        ArrayList<String[]> datos = new ArrayList<>();

        String sql = "SELECT u.usuario, u.contrasenia, am.nota " +
                     "FROM usuarios u " +
                     "JOIN alumno_materia am ON u.id = am.alumno_id " +
                     "WHERE am.materia_id = ?";

        try (Connection conn = conexionBD.conectar()) {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, materiaId);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String nombre = rs.getString("usuario");
                String pass = rs.getString("contrasenia");
                String nota = rs.getString("nota");

                datos.add(new String[]{nombre, pass, nota});
            }

        } catch (SQLException e) {
            System.out.println("Error al cargar alumnos: " + e.getMessage());
        }

        return datos;
    }
    
    public int obtenerIdMateria(String nombreMateria) {

        String sql = "SELECT id FROM materias WHERE nombre = ?";

        try (Connection conn = conexionBD.conectar()) {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nombreMateria);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener id materia: " + e.getMessage());
        }

        return -1;
    }
    
    public ArrayList<String[]> buscarAlumnosPorNombre(int materiaId, String nombre) {

        ArrayList<String[]> datos = new ArrayList<>();

        String sql = "SELECT u.usuario, u.contrasenia, am.nota " +
                     "FROM usuarios u " +
                     "JOIN alumno_materia am ON u.id = am.alumno_id " +
                     "WHERE am.materia_id = ? AND u.usuario LIKE ?";

        try (Connection conn = conexionBD.conectar()) {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, materiaId);
            stmt.setString(2, "%" + nombre + "%"); // búsqueda parcial

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String usuario = rs.getString("usuario");
                String pass = rs.getString("contrasenia");
                String nota = rs.getString("nota");

                datos.add(new String[]{usuario, pass, nota});
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar alumnos: " + e.getMessage());
        }

        return datos;
    }
    
    public void actualizarNota(String usuario, int materiaId, String nota) {

        String sql;

        if (nota == null || nota.isEmpty()) {
            sql = "UPDATE alumno_materia am " +
                  "JOIN usuarios u ON am.alumno_id = u.id " +
                  "SET am.nota = NULL " +
                  "WHERE u.usuario = ? AND am.materia_id = ?";
        } else {
            sql = "UPDATE alumno_materia am " +
                  "JOIN usuarios u ON am.alumno_id = u.id " +
                  "SET am.nota = ? " +
                  "WHERE u.usuario = ? AND am.materia_id = ?";
        }

        try (Connection conn = conexionBD.conectar()) {
            PreparedStatement stmt = conn.prepareStatement(sql);

            if (nota == null || nota.isEmpty()) {
                stmt.setString(1, usuario);
                stmt.setInt(2, materiaId);
            } else {
                stmt.setDouble(1, Double.parseDouble(nota));
                stmt.setString(2, usuario);
                stmt.setInt(3, materiaId);
            }

            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al actualizar nota: " + e.getMessage());
        }
    }
    
    public ArrayList<String[]> obtenerMateriasYNotasAlumno(int alumnoId, String materia) {

        ArrayList<String[]> datos = new ArrayList<>();

        String sql;

        // Si selecciona TODAS
        if (materia.equals("Todas")) {
            sql = "SELECT m.nombre, am.nota " +
                  "FROM materias m " +
                  "JOIN alumno_materia am ON m.id = am.materia_id " +
                  "WHERE am.alumno_id = ?";
        } 
        // Si selecciona UNA materia
        else {
            sql = "SELECT m.nombre, am.nota " +
                  "FROM materias m " +
                  "JOIN alumno_materia am ON m.id = am.materia_id " +
                  "WHERE am.alumno_id = ? AND m.nombre = ?";
        }

        try (Connection conn = conexionBD.conectar()) {
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, alumnoId);

            if (!materia.equals("Todas")) {
                stmt.setString(2, materia);
            }

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String nombreMateria = rs.getString("nombre");
                String nota = rs.getString("nota");

                datos.add(new String[]{nombreMateria, nota});
            }

        } catch (SQLException e) {
            System.out.println("Error al cargar materias alumno: " + e.getMessage());
        }

        return datos;
    }
    
}



