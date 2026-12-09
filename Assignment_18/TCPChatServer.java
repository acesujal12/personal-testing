import java.io.*;
import java.net.*;
import java.util.*;

public class TCPChatServer {
    static ArrayList<PrintWriter> clients = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5000);
        System.out.println("TCP Chat Server started on port 5000...");

        while (true) {
            Socket s = ss.accept();
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            clients.add(out);
            System.out.println("New client joined! Total: " + clients.size());

            // One background thread per client to listen and broadcast
            new Thread(() -> {
                try {
                    String msg;
                    while ((msg = in.readLine()) != null) {
                        System.out.println(msg);
                        for (PrintWriter c : clients) {
                            if (c != out) c.println(msg);
                        }
                    }
                } catch (Exception e) {}
            }).start();
        }
    }
}