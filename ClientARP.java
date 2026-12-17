import java.io.*;
import java.net.*;

class ClientARP {
    public static void main(String args[]) {
        try {
            Socket s = new Socket("localhost", 9999);
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            DataInputStream din = new DataInputStream(s.getInputStream());
            DataOutputStream dout = new DataOutputStream(s.getOutputStream());
            System.out.println("Enter the Logical Address (IP):");
            String str1 = br.readLine();
            dout.writeUTF(str1);
            String str = din.readUTF();
            System.out.println("The Physical Address is: " + str);
            s.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
