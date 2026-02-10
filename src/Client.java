import java.io.IOException;
import java.net.Socket;

public class Client {
    private String nome;
    private String colore;
    private Socket socket;

    public Client(String nome) {
        this.nome = nome;
    }

    int connetti(String nomeServer, int portaServer) {
        try {
            socket = new Socket(nomeServer, portaServer);
            return 1;
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    void scrivi() {}

    void leggi() {}

    void chiudi() {}
}
