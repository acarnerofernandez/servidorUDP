import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Escribe varias palabras separadas por espacio: ");
        String mensaje = sc.nextLine();

        DatagramSocket socket = new DatagramSocket();
        socket.setSoTimeout(2000); 

        byte[] datosEnvio = mensaje.getBytes();
        InetAddress ip = InetAddress.getByName("localhost");
        DatagramPacket paqueteEnvio = new DatagramPacket(datosEnvio, datosEnvio.length, ip, 9876);

        byte[] buffer = new byte[1024];
        DatagramPacket paqueteRecibido = new DatagramPacket(buffer, buffer.length);

        boolean recibido = false;

        for (int i = 1; i <= 3; i++) {
            try {
                System.out.println("Intento " + i + "...");
                socket.send(paqueteEnvio);
                socket.receive(paqueteRecibido);

                String respuesta = new String(paqueteRecibido.getData(), 0, paqueteRecibido.getLength());
                System.out.println("Respuesta: " + respuesta);
                recibido = true;
                break;
            } catch (SocketTimeoutException e) {

            }
        }

        if (!recibido) {
            System.out.println("Servidor no disponible");
        }

        socket.close();
        sc.close();
    }
}