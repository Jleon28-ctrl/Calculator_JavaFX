module ec.edu.esfot.calculadora {
    requires javafx.controls;
    requires javafx.fxml;


    opens ec.edu.esfot.calculadora to javafx.fxml;
    exports ec.edu.esfot.calculadora;
}