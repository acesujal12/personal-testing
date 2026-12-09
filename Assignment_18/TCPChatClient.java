import java.io.*;
import java.net.*;
import java.util.Scanner;

public class TCPChatClient {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5000);
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        // Ear: Background thread prints incoming chat messages
        new Thread(() -> {
            try {
                String msg;
                while ((msg = in.readLine()) != null) System.out.println(msg);
            } catch (Exception e) {}
        }).start();

        // Mouth: Main thread sends what you type
        while (true) {
            out.println(name + ": " + sc.nextLine());
        }
    }
}