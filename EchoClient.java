import java.io.*;
import java.net.*;

public class EchoClient {
    public static void main(String args[]) throws Exception {
        Socket client = new Socket("127.0.0.1", 5678);
        BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
        DataOutputStream out = new DataOutputStream(client.getOutputStream());
        String message;
        System.out.println("Enter message:");
        while ((message = userInput.readLine()) != null) {
            out.writeBytes(message + "\n");
            System.out.println("Echoed message: " + in.readLine());
        }
        in.close();
        out.close();
        client.close();
    }
}
