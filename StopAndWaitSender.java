import java.io.*;
import java.net.*;

public class StopAndWaitSender {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 12345);
             BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in =
                 new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            String message;
            String ack;
            while (true) {
                System.out.print("Enter message to send (type exit to stop): ");
                message = userInput.readLine();
                if (message.equalsIgnoreCase("exit")) {
                    out.println("exit");
                    break;
                }
                // Send message
                out.println(message);
                System.out.println("Sent: " + message);
                // Wait for ACK
                ack = in.readLine();
                if ("ACK".equals(ack)) {
                    System.out.println("Acknowledgment received.\n");
                } else {
                    System.out.println("Acknowledgment failed. Resending...\n");
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
