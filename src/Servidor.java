import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Servidor {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(9876);
        System.out.println("Servidor UDP listo en puerto 9876...");
        byte[] buffer = new byte[1024];

        while (true) {
            DatagramPacket paqueteRecibido = new DatagramPacket(buffer, buffer.length);
            socket.receive(paqueteRecibido);

            String texto = new String(paqueteRecibido.getData(), 0, paqueteRecibido.getLength());
            String[] palabras = texto.split(" ");

            String masLarga = "";
            for (String p : palabras) {
                if (p.length() > masLarga.length()) {
                    masLarga = p;
                }
            }

            String respuesta = masLarga + " (" + masLarga.length() + " letras)";
            byte[] datosRespuesta = respuesta.getBytes();

            DatagramPacket paqueteEnvio = new DatagramPacket(
                    datosRespuesta,
                    datosRespuesta.length,
                    paqueteRecibido.getAddress(),
                    paqueteRecibido.getPort()
            );
            socket.send(paqueteEnvio);
        }
    }
}