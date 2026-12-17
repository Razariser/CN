# Computer Networks Lab Programs

Run each command inside the experiment's folder.
For client/server programs, start the server first, in its own terminal.

| Folder | Compile | Run |
|---|---|---|
| 01b-ping | `javac *.java` | `java PingServer`, then `java PingClient` |
| 02a-echo | `javac *.java` | `java EchoServer`, then `java EchoClient` |
| 02b-chat | `javac *.java` | `java GossipServer`, then `java GossipClient` |
| 03a-stop-and-wait | `javac *.java` | `java StopAndWaitReceiver`, then `java StopAndWaitSender` |
| 03b-sliding-window | `javac *.java` | `java SlidingWindowServer`, then `java SlidingWindowClient` |
| 04-http-download | `javac Download.java` | `java Download` |
| 05-remote-command | `javac -cp .:jsch-0.1.55.jar RemoteCommandExecution.java` | `java -cp .:jsch-0.1.55.jar RemoteCommandExecution` |
| 06-dns | `javac DNS.java` | `java DNS` |
| 07-rmi | `javac *.java` | `rmiregistry 1099`, `java Server`, `java Client` (3 terminals) |
| 08a-arp | `javac *.java` | `java ServerARP`, then `java ClientARP` |
| 08b-rarp | `javac *.java` | `java ServerRARP`, then `java ClientRARP` |
| 09-subnetting | `javac Subnet1.java` | `java Subnet1` |
| 10b-leaky-bucket | `javac LeakyBucket.java` | `java LeakyBucket` |
| 11a-distance-vector | - | `ns dv.tcl` |
| 11b-link-state | - | `ns ls.tcl` |
| 12-hamming-code | `gcc hamming.c -o hamming -lm` | `./hamming` |

Experiment 5 needs the JSch library and an SSH server. Download the JAR into its folder:

    wget https://repo1.maven.org/maven2/com/jcraft/jsch/0.1.55/jsch-0.1.55.jar

Set your own SSH username and password in the source. Do not commit real credentials.

NS2 experiments: `sudo apt install ns2 nam`
