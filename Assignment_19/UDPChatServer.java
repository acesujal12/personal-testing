import java.net.*;
import java.util.*;

public class UDPChatServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket(5000);
        ArrayList<SocketAddress> clients = new ArrayList<>();
        byte[] buf = new byte[1024];
        System.out.println("UDP Chat Server started on port 5000...");

        while (true) {
            DatagramPacket dp = new DatagramPacket(buf, buf.length);
            ds.receive(dp);

            SocketAddress sender = dp.getSocketAddress();
            if (!clients.contains(sender)) clients.add(sender);

            String msg = new String(dp.getData(), 0, dp.getLength());
            System.out.println(msg);

            byte[] data = msg.getBytes();
            for (SocketAddress c : clients) {
                if (!c.equals(sender)) {
                    ds.send(new DatagramPacket(data, data.length, c));
                }
            }
        }
    }
}