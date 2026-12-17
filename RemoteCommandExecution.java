import com.jcraft.jsch.*;
import java.io.InputStream;

public class RemoteCommandExecution {
    public static void main(String[] args) {
        String host = "localhost"; // Remote host (use IP for real remote system)
        String username = "linuxguru"; // SSH username
        String password = "linuxguru"; // SSH password
        String command = "date"; // Command to execute
        Session session = null;
        ChannelExec channel = null;
        try {
            // Create JSch object
            JSch jsch = new JSch();
            // Create SSH session
            session = jsch.getSession(username, host, 22);
            session.setPassword(password);
            // Disable host key checking (for lab use only)
            session.setConfig("StrictHostKeyChecking", "no");
            // Connect to remote server
            session.connect();
            System.out.println("Connected to remote server");
            // Open exec channel
            channel = (ChannelExec) session.openChannel("exec");
            channel.setCommand(command);
            channel.setErrStream(System.err);
            InputStream in = channel.getInputStream();
            channel.connect();
            System.out.println("Executing command: " + command);
            System.out.println("Output:\n");
            byte[] buffer = new byte[1024];
            while (true) {
                while (in.available() > 0) {
                    int i = in.read(buffer, 0, 1024);
                    if (i < 0)
                        break;
                    System.out.print(new String(buffer, 0, i));
                }
                if (channel.isClosed()) {
                    if (in.available() > 0)
                        continue;
                    System.out.println("\nExit Status: " + channel.getExitStatus());
                    break;
                }
                Thread.sleep(100);
            }
        } catch (Exception e) {
            System.out.println("Error during remote command execution:");
            e.printStackTrace();
        } finally {
            // Cleanup
            if (channel != null)
                channel.disconnect();
            if (session != null)
                session.disconnect();
            System.out.println("\nDisconnected from server");
        }
    }
}
