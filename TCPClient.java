import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class TCPClient {
    public static void main(String[] args) {
        String serverAddress = "localhost"; // or server IP
        int port = 8080;

        try (Socket socket = new Socket(serverAddress, port)) {
            System.out.println("Connected to the server!");

            // Streams for communication
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader console = new BufferedReader(new InputStreamReader(System.in));

            String serverMessage;
            while (true) {
                // Send message to server
                System.out.print("Client: ");
                String clientMessage = console.readLine();
                out.println(clientMessage);

                if (clientMessage.equalsIgnoreCase("exit")) {
                    System.out.println("Closing connection...");
                    break;
                }

                // Read server response
                serverMessage = in.readLine();
                if (serverMessage == null) {
                    System.out.println("Server disconnected.");
                    break;
                }
                System.out.println("Server: " + serverMessage);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
