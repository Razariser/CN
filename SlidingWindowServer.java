import java.io.*;
import java.net.*;
import java.util.Random;

public class SlidingWindowServer {
    private static final int PORT = 5000;
    private static final double PACKET_LOSS_PROBABILITY = 0.2;
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server is listening on port " + PORT);
            Socket socket = serverSocket.accept();
            System.out.println("Client connected.");
            DataInputStream in = new DataInputStream(socket.getInputStream());
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            int expectedSeqNum = 0;
            Random random = new Random();
            while (true) {
                int receivedSeqNum = in.readInt();
                if (receivedSeqNum == -1) {
                    System.out.println("End of transmission.");
                    break;
                }
                System.out.println("Received packet: " + receivedSeqNum);
                // Simulate packet loss
                if (random.nextDouble() < PACKET_LOSS_PROBABILITY) {
                    System.out.println("Simulated packet loss for packet: " + receivedSeqNum);
                    continue;
                }
                if (receivedSeqNum == expectedSeqNum) {
                    System.out.println("Acknowledging packet: " + receivedSeqNum);
                    out.writeInt(receivedSeqNum);
                    out.flush();
                    expectedSeqNum++;
                } else {
                    System.out.println("Out-of-order packet discarded.");
                }
            }
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
