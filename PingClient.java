import java.io.*;
import java.net.*;

class PingClient {
    public static void main(String args[]) throws Exception {
        Socket s = new Socket("127.0.0.1", 5555);
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        int c = 0;
        long t1, t2;
        while (c < 4) {
            t1 = System.currentTimeMillis();
            out.println("Welcome to network programming world");
            System.out.println(in.readLine());
            t2 = System.currentTimeMillis();
            System.out.println("RTT = " + (t2 - t1) + " ms");
            c++;
        }
        s.close();
    }
}
