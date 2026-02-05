import java.io.IOException;
import java.net.ServerSocket;

public class Mainserver {
    public static void main(String[] args) {
        int porta =12345;
        Server server
       try {
           server = new server(porta);

           Socket socket = server.attendi();

       }catch (IOException e){
           e.printStackTrace();
           System.exit(1);
       }


    }
}

