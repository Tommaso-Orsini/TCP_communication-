import java.net.Socket;

public class Mainserver {
    public static void main(String[] args) {
        int porta = 12345;
        Server server;

        try {
            server = new Server(porta);
            Socket socket = server.attendi();
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }
}


