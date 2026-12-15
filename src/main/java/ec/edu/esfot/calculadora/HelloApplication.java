package ec.edu.esfot.calculadora;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    // variables para guardar los datos
    private TextField pantalla;
    private Label mensaje;
    private double numero1 = 0;
    private double numero2 = 0;
    private String operacion = "";

    @Override
    public void start(Stage stage) {

        // campo donde se muestran los numeros
        pantalla = new TextField("0");
        pantalla.setEditable(false);
        pantalla.setPrefHeight(55);
        pantalla.setStyle(
                "-fx-font-size: 22px;" +
                        "-fx-background-color: #111A22;" +
                        "-fx-text-fill: #E8F1F8;" +
                        "-fx-border-color: #2A3A46;" +
                        "-fx-border-radius: 8px;" +
                        "-fx-background-radius: 8px;" +
                        "-fx-padding: 8px;"
        );

        // label para el resultado
        mensaje = new Label("Resultado: ");
        mensaje.setStyle("-fx-font-size: 14px; -fx-text-fill: #7FE7C4;");

        // botones de los numeros
        Button b1 = crearBotonNumero("1");
        Button b2 = crearBotonNumero("2");
        Button b3 = crearBotonNumero("3");
        Button b4 = crearBotonNumero("4");
        Button b5 = crearBotonNumero("5");
        Button b6 = crearBotonNumero("6");
        Button b7 = crearBotonNumero("7");
        Button b8 = crearBotonNumero("8");
        Button b9 = crearBotonNumero("9");
        Button b0 = crearBotonNumero("0");

        // botones de las operaciones
        Button btnSuma = crearBotonOperacion("+");
        Button btnResta = crearBotonOperacion("-");
        Button btnMulti = crearBotonOperacion("*");
        Button btnDiv = crearBotonOperacion("/");
        Button btnIgual = crearBotonOperacion("=");
        Button btnLimpiar = crearBotonOperacion("C");

        // eventos de los botones de operacion
        btnSuma.setOnAction(e -> {
            numero1 = Double.parseDouble(pantalla.getText());
            operacion = "+";
            pantalla.setText("0");
        });

        btnResta.setOnAction(e -> {
            numero1 = Double.parseDouble(pantalla.getText());
            operacion = "-";
            pantalla.setText("0");
        });

        btnMulti.setOnAction(e -> {
            numero1 = Double.parseDouble(pantalla.getText());
            operacion = "*";
            pantalla.setText("0");
        });

        btnDiv.setOnAction(e -> {
            numero1 = Double.parseDouble(pantalla.getText());
            operacion = "/";
            pantalla.setText("0");
        });

        // al presionar igual se hace el calculo
        btnIgual.setOnAction(e -> {
            numero2 = Double.parseDouble(pantalla.getText());

            if (operacion.equals("+")) {
                mensaje.setText("Resultado: " + (numero1 + numero2));
            } else if (operacion.equals("-")) {
                mensaje.setText("Resultado: " + (numero1 - numero2));
            } else if (operacion.equals("*")) {
                mensaje.setText("Resultado: " + (numero1 * numero2));
            } else if (operacion.equals("/")) {
                if (numero2 == 0) {
                    mensaje.setText("No se puede dividir para 0");
                } else {
                    mensaje.setText("Resultado: " + (numero1 / numero2));
                }
            }
        });

        // boton para limpiar todo
        btnLimpiar.setOnAction(e -> {
            pantalla.setText("0");
            mensaje.setText("Resultado: ");
            numero1 = 0;
            numero2 = 0;
            operacion = "";
        });

        // se arman las filas de botones
        HBox fila1 = new HBox(8, b7, b8, b9, btnDiv);
        HBox fila2 = new HBox(8, b4, b5, b6, btnMulti);
        HBox fila3 = new HBox(8, b1, b2, b3, btnResta);
        HBox fila4 = new HBox(8, b0, btnLimpiar, btnIgual, btnSuma);

        // contenedor principal con el fondo degradado
        VBox root = new VBox(10);
        root.setPadding(new Insets(18));
        root.setStyle(
                "-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, " +
                        "#0A0B12 0%, #080C12 45%, #090F14 75%, #0C1216 100%);"
        );

        root.getChildren().add(pantalla);
        root.getChildren().add(mensaje);
        root.getChildren().add(fila1);
        root.getChildren().add(fila2);
        root.getChildren().add(fila3);
        root.getChildren().add(fila4);

        Scene scene = new Scene(root, 300, 360);
        stage.setTitle("Calculadora Básica");
        stage.setScene(scene);
        stage.show();
    }

    // metodo para crear los botones de numeros
    private Button crearBotonNumero(String numero) {
        Button b = new Button(numero);
        b.setPrefSize(62, 55);
        b.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-background-color: #1A2630;" +
                        "-fx-text-fill: #E8F1F8;" +
                        "-fx-background-radius: 8px;" +
                        "-fx-border-color: #2A3A46;" +
                        "-fx-border-radius: 8px;" +
                        "-fx-cursor: hand;"
        );

        // cuando pasa el mouse por encima cambia de color
        b.setOnMouseEntered(e -> b.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-background-color: #263847;" +
                        "-fx-text-fill: #FFFFFF;" +
                        "-fx-background-radius: 8px;" +
                        "-fx-border-color: #3D566B;" +
                        "-fx-border-radius: 8px;" +
                        "-fx-cursor: hand;"
        ));

        // cuando el mouse sale vuelve al color normal
        b.setOnMouseExited(e -> b.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-background-color: #1A2630;" +
                        "-fx-text-fill: #E8F1F8;" +
                        "-fx-background-radius: 8px;" +
                        "-fx-border-color: #2A3A46;" +
                        "-fx-border-radius: 8px;" +
                        "-fx-cursor: hand;"
        ));

        b.setOnAction(e -> {
            if (pantalla.getText().equals("0")) {
                pantalla.setText(numero);
            } else {
                pantalla.setText(pantalla.getText() + numero);
            }
        });
        return b;
    }

    // metodo para crear los botones de operaciones
    private Button crearBotonOperacion(String texto) {
        Button b = new Button(texto);
        b.setPrefSize(62, 55);
        b.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-background-color: #16C7A4;" +
                        "-fx-text-fill: #06141A;" +
                        "-fx-background-radius: 8px;" +
                        "-fx-cursor: hand;"
        );

        // efecto hover en las operaciones
        b.setOnMouseEntered(e -> b.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-background-color: #2BE0BC;" +
                        "-fx-text-fill: #06141A;" +
                        "-fx-background-radius: 8px;" +
                        "-fx-cursor: hand;"
        ));

        // vuelve a la normalidad al salir
        b.setOnMouseExited(e -> b.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-background-color: #16C7A4;" +
                        "-fx-text-fill: #06141A;" +
                        "-fx-background-radius: 8px;" +
                        "-fx-cursor: hand;"
        ));

        return b;
    }

    public static void main(String[] args) {
        launch(args);
    }
}