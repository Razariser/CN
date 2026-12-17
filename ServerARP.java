import java.io.*;
import java.net.*;

class ServerARP {
    public static void main(String args[]) {
        try {
            ServerSocket ss = new ServerSocket(9999);
            System.out.println("Server is waiting for client connection...");
            Socket s = ss.accept();
            DataInputStream din = new DataInputStream(s.getInputStream());
            DataOutputStream dout = new DataOutputStream(s.getOutputStream());
            String str = din.readUTF();
            System.out.println("Client requested ARP for IP: " + str);
            // ARP Table (Predefined IP and MAC mappings)
            String ip[] = {"165.165.80.80", "165.165.79.1", "192.168.1.1"};
            String mac[] = {"6A:08:AA:C2", "8A:BC:E3:FA", "00:1B:44:11"};
            String response = "MAC Address Not Found";
            for (int i = 0; i < ip.length; i++) {
                if (str.equals(ip[i])) {
                    response = mac[i];
                    break;
                }
            }
            dout.writeUTF(response);
            s.close();
            ss.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
