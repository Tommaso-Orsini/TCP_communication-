public class Mainclient {
    public static void main(String[] args) {
        Client client = new Client("Tommaso");

        client.connetti("localHost",12345);
    }
}
