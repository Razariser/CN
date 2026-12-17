import java.io.*;

public class Subnet1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("ENTER IP (e.g., 192.168.1.1):");
        String ip = br.readLine();
        String checkclass = ip.substring(0, ip.indexOf('.'));
        int cc = Integer.parseInt(checkclass);
        String mask = "";
        if (cc >= 1 && cc <= 127) {
            mask = "255.0.0.0";
            System.out.println("Class A IP Address");
        } else if (cc >= 128 && cc <= 191) {
            mask = "255.255.0.0";
            System.out.println("Class B IP Address");
        } else if (cc >= 192 && cc <= 223) {
            mask = "255.255.255.0";
            System.out.println("Class C IP Address");
        } else if (cc >= 224 && cc <= 239) {
            System.out.println("Class D IP Address (Multicasting)");
            return;
        } else if (cc >= 240 && cc <= 254) {
            System.out.println("Class E IP Address (Experimental Use)");
            return;
        }
        System.out.println("SUBNET MASK:");
        System.out.println(mask);
        String[] ipAddrParts = ip.split("\\.");
        String[] maskParts = mask.split("\\.");
        String networkAddr = "";
        String lastAddr = "";
        for (int i = 0; i < 4; i++) {
            int x = Integer.parseInt(ipAddrParts[i]);
            int y = Integer.parseInt(maskParts[i]);
            int z = x & y;
            networkAddr += z + ".";
            int w = z | (y ^ 255);
            lastAddr += w + ".";
        }
        System.out.println("First IP of block: " + networkAddr);
        System.out.println("Last IP of block: " + lastAddr);
    }
}
