import java.io.*;
import java.net.*;

public class EchoServer {
    public static void main(String args[]) throws Exception {
        ServerSocket server = new ServerSocket(5678);
        System.out.println("Server started... Waiting for client");
        Socket client = server.accept();
        System.out.println("Client connected");
        BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
        DataOutputStream out = new DataOutputStream(client.getOutputStream());
        String message;
        while ((message = in.readLine()) != null) {
            System.out.println("Message from client: " + message);
            out.writeBytes(message + "\n");
        }
        in.close();
        out.close();
        client.close();
        server.close();
    }
}
