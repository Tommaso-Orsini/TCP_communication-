import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private ServerSocket serverSocket;
    private Socket clientSocket;
    private int porta;

    public Server(int porta) {
        this.porta = porta;

        try {
            serverSocket = new ServerSocket(porta);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Socket attendi() {
        try {
            clientSocket = serverSocket.accept();
            return clientSocket;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }


        public void scrivi(){}

    public void leggi(){}

    public void chiudi(){}

    public void termina(){}

}
