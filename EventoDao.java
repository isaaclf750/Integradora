package mx.edu.utez.integradora.Proyecto.models.dao;

import com.calendarfx.model.Entry;
import mx.edu.utez.integradora.Proyecto.utils.OracleDatabaseConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class EventoDao {

    public static void main(String[] args) {
        // Crear una entrada de ejemplo
        Entry<String> ejemploEntry = new Entry<>("Evento de prueba");
        ejemploEntry.setLocation("Sala X");
        ejemploEntry.setInterval(LocalDateTime.now(), LocalDateTime.now().plusHours(1));

        EventoDao manager = new EventoDao();
        manager.guardarEvento(ejemploEntry, 1); // ejemplo con usuario ID 1
    }

    /**
     * Guarda un evento en la base de datos Oracle.
     *
     * @param entry     Evento desde CalendarFX
     * @param usuarioId ID del usuario al que pertenece el evento
     */
    public void guardarEvento(Entry<String> entry, int usuarioId) {
        String sql = "INSERT INTO EventoUsuario (nombre, descripcion, hora_inicio, hora_final, lugar, usuario_id) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = OracleDatabaseConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, entry.getTitle()); // nombre
            stmt.setString(2, entry.getTitle() != null ? entry.getTitle() : ""); // descripcion (opcional)
            stmt.setTimestamp(3, Timestamp.valueOf(entry.getStartAsLocalDateTime())); // hora_inicio
            stmt.setTimestamp(4, Timestamp.valueOf(entry.getEndAsLocalDateTime()));   // hora_final
            stmt.setString(5, entry.getLocation()); // lugar
            stmt.setInt(6, usuarioId); // usuario_id

            int affectedRows = stmt.executeUpdate();

            if (affectedRows > 0) {
                System.out.println("Evento guardado exitosamente.");
            } else {
                System.out.println("No se pudo guardar el evento.");
            }

        } catch (SQLException e) {
            System.err.println("Error al guardar el evento:");
            e.printStackTrace();
        }
    }
}

