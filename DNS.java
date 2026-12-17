import java.net.*;
import java.io.*;

public class DNS {
    public static void main(String[] args) {
        int n;
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        try {
            do {
                System.out.println("\nMenu:\n1. DNS\n2. Reverse DNS\n3. Exit");
                System.out.println("\nEnter your choice:");
                n = Integer.parseInt(in.readLine());
                if (n == 1) {
                    System.out.println("\nEnter Host Name: ");
                    String hname = in.readLine();
                    InetAddress address = InetAddress.getByName(hname);
                    System.out.println("Host Name: " + address.getHostName());
                    System.out.println("IP: " + address.getHostAddress());
                } else if (n == 2) {
                    System.out.println("\nEnter IP Address: ");
                    String ipstr = in.readLine();
                    InetAddress ia = InetAddress.getByName(ipstr);
                    System.out.println("IP: " + ipstr);
                    System.out.println("Host Name: " + ia.getHostName());
                }
            } while (n != 3);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Program Terminated.");
    }
}
