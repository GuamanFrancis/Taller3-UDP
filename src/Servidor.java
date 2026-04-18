import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Servidor {
    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket(5000);
            System.out.println("Servidor UDP iniciado en el puerto 5000");

            while (true) {
                byte[] buffer = new byte[1024];
                DatagramPacket paqueteRecibido = new DatagramPacket(buffer, buffer.length);
                socket.receive(paqueteRecibido);

                String mensaje = new String(
                        paqueteRecibido.getData(),
                        0,
                        paqueteRecibido.getLength()
                );

                System.out.println("Mensaje recibido desde " +
                        paqueteRecibido.getAddress() + ":" + paqueteRecibido.getPort());
                System.out.println("Contenido: " + mensaje);

                String[] datos = mensaje.split(",");
                String operacion = datos[0].trim();
                int num1 = Integer.parseInt(datos[1].trim());
                int num2 = Integer.parseInt(datos[2].trim());

                int resultado = 0;
                if (operacion.equalsIgnoreCase("SUMA")) {
                    resultado = num1 + num2;
                } else if (operacion.equalsIgnoreCase("RESTA")) {
                    resultado = num1 - num2;
                } else if (operacion.equalsIgnoreCase("MULTIPLICACION")) {
                    resultado = num1 * num2;
                } else if (operacion.equalsIgnoreCase("DIVISION")) {
                    if (num2 == 0) {
                        String respuesta = "No se puede dividir para 0";
                        byte[] respuestaBytes = respuesta.getBytes();

                        DatagramPacket paqueteRespuesta = new DatagramPacket(
                                respuestaBytes,
                                respuestaBytes.length,
                                paqueteRecibido.getAddress(),
                                paqueteRecibido.getPort()
                        );
                        socket.send(paqueteRespuesta);
                        System.out.println("Respuesta enviada a " +
                                paqueteRecibido.getAddress() + ":" + paqueteRecibido.getPort());
                        continue;
                    }
                    resultado = num1 / num2;
                }

                String respuesta = "Resultado: " + resultado;
                byte[] respuestaBytes = respuesta.getBytes();

                DatagramPacket paqueteRespuesta = new DatagramPacket(
                        respuestaBytes,
                        respuestaBytes.length,
                        paqueteRecibido.getAddress(),
                        paqueteRecibido.getPort()
                );
                socket.send(paqueteRespuesta);
                System.out.println("Respuesta enviada a " +
                        paqueteRecibido.getAddress() + ":" + paqueteRecibido.getPort());
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
