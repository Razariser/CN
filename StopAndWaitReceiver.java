import java.io.*;
import java.net.*;

public class StopAndWaitReceiver {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(12345)) {
            System.out.println("Receiver waiting for connection...");
            try (Socket clientSocket = serverSocket.accept();
                 BufferedReader in =
                     new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                 PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {
                System.out.println("Sender connected.");
                String message;
                while (true) {
                    message = in.readLine();
                    if (message == null || message.equalsIgnoreCase("exit")) {
                        System.out.println("Transmission ended.");
                        break;
                    }
                    System.out.println("Received: " + message);
                    // Send ACK
                    out.println("ACK");
                    System.out.println("Acknowledgment sent.\n");
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
