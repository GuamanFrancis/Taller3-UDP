import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Cliente extends Application {

    @FXML
    private TextField txtNumero1;

    @FXML
    private TextField txtNumero2;

    @FXML
    private ComboBox<String> cbOperacion;

    @FXML
    private Label lblResultado;

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(Cliente.class.getResource("calculadora.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root, 360, 240);
        stage.setTitle("Calculadora GUI-UDP");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void initialize() {
        cbOperacion.getItems().addAll("SUMA", "RESTA", "MULTIPLICACION", "DIVISION");
        cbOperacion.setValue("SUMA");
    }

    @FXML
    public void calcular() {
        try {
            DatagramSocket socket = new DatagramSocket();
            InetAddress ipServidor = InetAddress.getByName("localhost");

            String mensaje = cbOperacion.getValue() + "," + txtNumero1.getText() + "," + txtNumero2.getText();
            byte[] mensajeBytes = mensaje.getBytes();
            System.out.println("Enviando datos al servidor por " + ipServidor + ":5000");
            System.out.println("Contenido enviado: " + mensaje);

            DatagramPacket paqueteEnvio = new DatagramPacket(
                    mensajeBytes,
                    mensajeBytes.length,
                    ipServidor,
                    5000
            );
            socket.send(paqueteEnvio);

            byte[] buffer = new byte[1024];
            DatagramPacket paqueteRespuesta = new DatagramPacket(buffer, buffer.length);
            socket.receive(paqueteRespuesta);

            String respuesta = new String(
                    paqueteRespuesta.getData(),
                    0,
                    paqueteRespuesta.getLength()
            );
            System.out.println("Respuesta recibida desde " +
                    paqueteRespuesta.getAddress() + ":" + paqueteRespuesta.getPort());

            lblResultado.setText(respuesta);

            socket.close();
        } catch (Exception e) {
            lblResultado.setText("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
