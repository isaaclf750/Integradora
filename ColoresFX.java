package mx.edu.utez.integradora.Proyecto;

import com.calendarfx.model.Calendar;
import com.calendarfx.model.CalendarSource;
import com.calendarfx.model.Entry;
import com.calendarfx.view.CalendarView;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;

import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class ColoresFX implements Initializable {

    @FXML
    private CalendarView calendarView;

    @FXML
    private TextField eventTitleField;

    private CalendarSource misCalendarios; // ✅ ahora sí se usa esta instancia

    // Calendarios iniciales
    private Calendar calendarRojo;
    private Calendar calendarAzul;
    private Calendar calendarVerde;
    private Calendar calendarAmarillo;
    private Calendar calendarNaranja;
    private Calendar calendarMorado;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        calendarRojo = new Calendar("Citas");
        calendarRojo.setStyle(Calendar.Style.STYLE1);

        calendarAzul = new Calendar("Escuela");
        calendarAzul.setStyle(Calendar.Style.STYLE2);

        calendarVerde = new Calendar("Trabajo");
        calendarVerde.setStyle(Calendar.Style.STYLE3);

        calendarAmarillo = new Calendar("Deberes");
        calendarAmarillo.setStyle(Calendar.Style.STYLE4);

        calendarNaranja = new Calendar("Familia");
        calendarNaranja.setStyle(Calendar.Style.STYLE5);

        calendarMorado = new Calendar("Salidas");
        calendarMorado.setStyle(Calendar.Style.STYLE6);

        misCalendarios = new CalendarSource("Mis Calendarios"); // ✅ usar el atributo de clase
        misCalendarios.getCalendars().addAll(
                calendarRojo, calendarAzul, calendarVerde,
                calendarAmarillo, calendarNaranja, calendarMorado
        );

        calendarView.getCalendarSources().add(misCalendarios);
        calendarView.showMonthPage();

        calendarView.setShowToolBar(true);
        calendarView.setShowSearchResultsTray(true); // Este muestra el panel lateral de calendarios


    }

    @FXML
    private void onAddEvent() {
        String title = eventTitleField.getText();
        if (title == null || title.trim().isEmpty()) {
            return;
        }
        Entry<String> entry = new Entry<>(title);
        calendarRojo.addEntry(entry); // Puedes cambiar esto para agregarlo al calendario activo
        eventTitleField.clear();
    }

    // Agregar nuevo calendario al hacer click en "+"
    @FXML
    private void onAddCalendar() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Nuevo calendario");
        dialog.setHeaderText("Crear un nuevo calendario");
        dialog.setContentText("Nombre del calendario:");

        Optional<String> result = dialog.showAndWait();
        result.ifPresent(name -> {
            if (!name.trim().isEmpty()) {
                Calendar nuevoCalendario = new Calendar(name.trim());
                nuevoCalendario.setStyle(Calendar.Style.values()[
                        (int) (Math.random() * Calendar.Style.values().length)
                        ]);
                misCalendarios.getCalendars().add(nuevoCalendario);
            }
        });
    }
}
