package mx.edu.utez.integradora.Proyecto;

import com.calendarfx.model.Calendar;
import com.calendarfx.model.CalendarSource;
import com.calendarfx.model.Entry;
import com.calendarfx.view.CalendarView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import mx.edu.utez.integradora.Proyecto.models.Usuario;
import mx.edu.utez.integradora.Proyecto.models.dao.EventoDao;

import java.time.LocalDate;

public class HelloController {

    @FXML
    private TextField user;

    @FXML
    private PasswordField password;

    @FXML
    private CalendarView calendarView;

    @FXML
    private TextField eventTitleField;

    private Calendar calendarRojo;

    private static Usuario usuarioActual;

    @FXML
    public void initialize() {
        if (calendarView != null) {
            calendarRojo = new Calendar("Citas");
            calendarRojo.setStyle(Calendar.Style.STYLE1);

            CalendarSource misCalendarios = new CalendarSource("Mis Calendarios");
            misCalendarios.getCalendars().add(calendarRojo);

            calendarView.getCalendarSources().add(misCalendarios);
            calendarView.showMonthPage();
        }
    }

    // Método para manejar el login
    @FXML
    private void login(ActionEvent event) {
        String usuario = user.getText();
        String contra = password.getText();

        if (usuario.isEmpty() || contra.isEmpty()) {
            mostrarAlerta("Campos vacíos", "Por favor, ingresa usuario y contraseña.");
            return;
        }

        Usuario u = new Usuario();
        u.setEmail(usuario.trim());
        u.setContra(contra.trim());

        if (u.login()) {
            usuarioActual = u;  // Usuario ya tiene el ID cargado desde login()

            mostrarAlerta("Bienvenido", "Bienvenido " + usuarioActual.getEmail());

            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("calendarfx.fxml"));
                Parent root = loader.load();

                // Pasar usuario actual al nuevo controlador
                HelloController controller = loader.getController();
                controller.setUsuarioActual(usuarioActual);

                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setMaximized(true);
                stage.show();

            } catch (Exception e) {
                e.printStackTrace();
                mostrarAlerta("Error", "Error al cargar la interfaz principal.");
            }

        } else {
            mostrarAlerta("Acceso denegado", "Usuario o contraseña incorrectos.");
        }
    }

    @FXML
    private void onAddEvent() {
        if (calendarRojo == null) return;

        String title = eventTitleField.getText();
        if (title == null || title.trim().isEmpty()) {
            mostrarAlerta("Campo vacío", "Escribe un título para el evento.");
            return;
        }

        Entry<String> entry = new Entry<>(title);
        entry.changeStartDate(LocalDate.now());
        entry.changeEndDate(LocalDate.now());
        calendarRojo.addEntry(entry);

        if (usuarioActual != null) {
            EventoDao dao = new EventoDao();
            dao.guardarEvento(entry, usuarioActual.getId());
        }

        eventTitleField.clear();
    }

    public void setUsuarioActual(Usuario usuario) {
        usuarioActual = usuario;
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}

