import java.io.*;
import java.net.*;

class PingServer {
    public static void main(String args[]) throws Exception {
        ServerSocket ss = new ServerSocket(5555);
        Socket s = ss.accept();
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        int c = 0;
        while (c < 4) {
            String str = in.readLine();
            if (str == null)
                break;
            out.println("Reply from " + InetAddress.getLocalHost() + " : Length = " + str.length());
            c++;
        }
        s.close();
        ss.close();
    }
}
