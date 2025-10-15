module co.edu.uniquindio.ejerciciopreparcial2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens co.edu.uniquindio.ejerciciopreparcial2 to javafx.fxml;
    exports co.edu.uniquindio.ejerciciopreparcial2;
}