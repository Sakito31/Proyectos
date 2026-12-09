module com.example.proyecto_pizzeria {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.proyecto_pizzeria.controllers to javafx.fxml;
    exports com.example.proyecto_pizzeria;
    opens com.example.proyecto_pizzeria.controllers.propietario to javafx.fxml;
    opens com.example.proyecto_pizzeria.controllers.cliente to javafx.fxml;
    opens com.example.proyecto_pizzeria.models to javafx.base;
}