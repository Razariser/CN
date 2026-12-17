import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;

public class Download {
    public static void main(String[] args) throws Exception {
        try {
            String fileName = "Scenery.png";
            String website =
                "https://images.unsplash.com/"
                + "photo-1516117505817-8f26dd5d1b78?q=80&w=2083&auto=format&fit=crop&ixlib=rb-4.1."
                + "0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D";
            System.out.println("Downloading File From: " + website);
            URL url = new URL(website);
            InputStream inputStream = url.openStream();
            OutputStream outputStream = new FileOutputStream(fileName);
            // Standard buffer size
            byte[] buffer = new byte[2048];
            int length = 0;
            // Read from input stream and write to file
            while ((length = inputStream.read(buffer)) != -1) {
                System.out.println("Buffer Read of length: " + length);
                outputStream.write(buffer, 0, length);
            }
            inputStream.close();
            outputStream.close();
            System.out.println(
                "Download Complete. Check your project folder for '" + fileName + "'");
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
            e.printStackTrace(); // Helps identify if it's a 403, 404, or IO error
        }
    }
}
