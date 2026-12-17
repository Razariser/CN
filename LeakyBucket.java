import java.util.*;

public class LeakyBucket {
    static int min(int x, int y) {
        return (x < y) ? x : y;
    }
    public static void main(String[] args) {
        int drop = 0, bucketSize, outputRate, time, stored = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Bucket Size:");
        bucketSize = sc.nextInt();
        System.out.println("Enter the Output Rate:");
        outputRate = sc.nextInt();
        System.out.println("Enter the Number of Seconds to Simulate:");
        time = sc.nextInt();
        int[] packets = new int[time];
        for (int i = 0; i < time; i++) {
            System.out.print("Enter packets at second " + (i + 1) + ": ");
            packets[i] = sc.nextInt();
        }
        System.out.println("\nSecond\tReceived\tSent\tRemaining\tDropped");
        System.out.println("--------------------------------------------------");
        for (int i = 0; i < time; i++) {
            stored += packets[i];
            if (stored > bucketSize) {
                drop = stored - bucketSize;
                stored = bucketSize;
            }
            int sent = min(stored, outputRate);
            stored -= sent;
            System.out.println(
                (i + 1) + "\t\t" + packets[i] + "\t\t" + sent + "\t\t" + stored + "\t\t" + drop);
            drop = 0;
        }
        sc.close();
    }
}
