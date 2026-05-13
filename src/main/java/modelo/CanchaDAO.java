/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author cript
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CanchaDAO {

    public boolean guardarCancha(Cancha cancha) {
        
        String sql = "INSERT INTO canchas (nombre, deporte, capacidad) VALUES (?, ?, ?)";

        try (Connection conn = ConexionDB.conectar(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, cancha.getNombre());
            pstmt.setString(2, cancha.getDeporte());
            pstmt.setInt(3, cancha.getCapacidad());

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0; // Retorna true si se guardó

        } catch (SQLException e) {
            System.out.println("Error en la BD: " + e.getMessage());
            return false;
        }
    }
    
    public void consultarCanchas() {

    String sql = "SELECT * FROM canchas";

    try (Connection conn = ConexionDB.conectar();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        var rs = pstmt.executeQuery();

        while (rs.next()) {

            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Nombre: " + rs.getString("nombre"));
            System.out.println("Deporte: " + rs.getString("deporte"));
            System.out.println("Capacidad: " + rs.getInt("capacidad"));
            System.out.println("----------------------");
        }

    } catch (SQLException e) {

        System.out.println("Error al consultar: " + e.getMessage());
    }
}

public boolean actualizarCapacidad(int id, int nuevaCapacidad) {

    String sql = "UPDATE canchas SET capacidad = ? WHERE id = ?";

    try (Connection conn = ConexionDB.conectar();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, nuevaCapacidad);
        pstmt.setInt(2, id);

        int filas = pstmt.executeUpdate();

        return filas > 0;

    } catch (SQLException e) {

        System.out.println("Error al actualizar: " + e.getMessage());

        return false;
    }
}

public boolean eliminarCancha(int id) {

    String sql = "DELETE FROM canchas WHERE id = ?";

    try (Connection conn = ConexionDB.conectar();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, id);

        int filas = pstmt.executeUpdate();

        return filas > 0;

    } catch (SQLException e) {

        System.out.println("Error al eliminar: " + e.getMessage());

        return false;
        }
    }
}

    

