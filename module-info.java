module mx.edu.utez.integradora.ProyectoIntegrador_ {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires java.desktop;
    requires com.calendarfx.view;
    requires ucp; // Asegúrate que el JAR está modularizado o agregado correctamente
    requires java.sql;
    requires java.logging;
    requires java.sql.rowset;

    opens mx.edu.utez.integradora.Proyecto to javafx.fxml;  // Cambiado aquí
    exports mx.edu.utez.integradora.Proyecto;
}

