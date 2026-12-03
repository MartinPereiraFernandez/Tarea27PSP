import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;

public class Servidor {
    public static void main(String args[]) throws Exception{
        DatagramSocket socket = new DatagramSocket(5555);
        byte[] buffer = new byte[1024];

        while (true){
            DatagramPacket recibido = new DatagramPacket(buffer, buffer.length);
            socket.receive(recibido);

            String mensaje = new String(recibido.getData(),0,recibido.getLength(),StandardCharsets.UTF_8);
            String palabras[] = mensaje.split(",");

            String masLarga = palabras[0];

            for (int i = 1;i<palabras.length;i++){
                if(palabras[i].length()>masLarga.length()) {
                    masLarga = palabras[i];
                }
            }
            String respuesta;
            respuesta = masLarga+" - "+masLarga.length()+" letras.";

            byte[] vuelta = respuesta.getBytes(StandardCharsets.UTF_8);
            socket.send(new DatagramPacket(vuelta,vuelta.length,recibido.getAddress(),recibido.getPort()));
        }
    }
}
