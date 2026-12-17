import java.io.*;
import java.net.*;

public class SlidingWindowClient {
    private static final String SERVER_IP = "localhost";
    private static final int SERVER_PORT = 5000;
    private static final int WINDOW_SIZE = 4;
    private static final int TOTAL_PACKETS = 10;
    public static void main(String[] args) {
        try (Socket socket = new Socket(SERVER_IP, SERVER_PORT);
             DataOutputStream out = new DataOutputStream(socket.getOutputStream());
             DataInputStream in = new DataInputStream(socket.getInputStream())) {
            int base = 0;
            int nextSeqNum = 0;
            socket.setSoTimeout(2000); // Timeout simulation
            while (base < TOTAL_PACKETS) {
                // Send packets within window
                while (nextSeqNum < base + WINDOW_SIZE && nextSeqNum < TOTAL_PACKETS) {
                    System.out.println("Sending packet: " + nextSeqNum);
                    out.writeInt(nextSeqNum);
                    out.flush();
                    nextSeqNum++;
                }
                try {
                    int ack = in.readInt();
                    System.out.println("Acknowledgment received for packet: " + ack);
                    base = ack + 1;
                } catch (SocketTimeoutException e) {
                    System.out.println("Timeout! Resending from packet: " + base);
                    nextSeqNum = base;
                }
            }
            // End transmission
            out.writeInt(-1);
            out.flush();
            System.out.println("All packets sent successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
