import java.net.*;
import java.util.Scanner;

public class UDPChatClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("localhost");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        // Register immediately with the server so you receive messages right away
        byte[] join = (name + " joined the chat").getBytes();
        ds.send(new DatagramPacket(join, join.length, ip, 5000));

        // Ear: Background thread prints incoming chat messages
        new Thread(() -> {
            try {
                byte[] buf = new byte[1024];
                while (true) {
                    DatagramPacket dp = new DatagramPacket(buf, buf.length);
                    ds.receive(dp);
                    System.out.println(new String(dp.getData(), 0, dp.getLength()));
                }
            } catch (Exception e) {}
        }).start();

        // Mouth: Main thread sends what you type
        while (true) {
            byte[] data = (name + ": " + sc.nextLine()).getBytes();
            ds.send(new DatagramPacket(data, data.length, ip, 5000));
        }
    }
}