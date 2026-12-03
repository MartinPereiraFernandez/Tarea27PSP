import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) throws IOException {
        boolean recibido = false;
        Scanner sc = new Scanner(System.in);

        List<String> palabras = new ArrayList<>();

        while(true){
            System.out.print("Introduce palabra(vacio para salir): >");
            String palabra = sc.nextLine().trim();
            if(palabra.isEmpty()){
                if(palabras.isEmpty()){
                    continue;
                }
                break;
            }
            palabras.add(palabra);
        }

        try (DatagramSocket socket = new DatagramSocket()) {
            socket.setSoTimeout(2000);

            for(int intentos= 0;intentos<3;intentos++){
                InetAddress servidor = InetAddress.getByName("localhost");

                String texto = String.join(",",palabras);

                byte[] datos = texto.getBytes("UTF-8");

                socket.send(new DatagramPacket(datos, datos.length, servidor, 5555));

                byte[] buffer = new byte[1024];
                DatagramPacket respuesta = new DatagramPacket(buffer, buffer.length);

                try{
                    socket.receive(respuesta);
                    System.out.println(new String(buffer, 0, respuesta.getLength(), StandardCharsets.UTF_8));
                    recibido = true;
                    break;
                } catch(SocketTimeoutException e){

                }
            }
            if(recibido == false){
                System.out.println("Servidor no disponible");
            }
        }
    }
}
