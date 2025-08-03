package mx.edu.utez.integradora.Proyecto.models;
import mx.edu.utez.integradora.Proyecto.utils.OracleDatabaseConnectionManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Usuario {
    private int id;
    private String email;
    private String contra;

    // Getters y setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getContra() {
        return contra;
    }
    public void setContra(String contra) {
        this.contra = contra;
    }

    // Login devuelve true si encontró usuario y guarda el id en el objeto
    public boolean login() {
        String sql = "SELECT * FROM Usuario WHERE LOWER(email) = LOWER(?) AND LOWER(\"CONTRASEÑA\") = LOWER(?)";
        try (Connection conn = OracleDatabaseConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, this.email.trim());
            stmt.setString(2, this.contra.trim());

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                this.id = rs.getInt("ID");  // Guardar el ID aquí
                this.email = rs.getString("EMAIL"); // Opcional, para asegurarte que esté correcto
                return true;
            } else {
                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

}


