import java.net.*;

public class SRClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket();
        ds.setSoTimeout(2000); // Wait max 2 seconds for ACK
        InetAddress ip = InetAddress.getByName("localhost");

        int total = 6, win = 3, base = 0;
        boolean[] acked = new boolean[total];
        byte[] buf = new byte[1024];

        while (base < total) {
            int end = Math.min(base + win, total);

            // 1. Send ONLY frames not yet ACKed in current window
            for (int i = base; i < end; i++) {
                if (!acked[i]) {
                    System.out.println("Sent Frame " + i);
                    byte[] data = String.valueOf(i).getBytes();
                    ds.send(new DatagramPacket(data, data.length, ip, 3333));
                }
            }

            // 2. Collect individual ACKs and slide window forward
            try {
                while (base < end) {
                    DatagramPacket dp = new DatagramPacket(buf, buf.length);
                    ds.receive(dp);
                    int ack = Integer.parseInt(new String(dp.getData(), 0, dp.getLength()).trim());
                    System.out.println("Received ACK " + ack);
                    acked[ack] = true;
                    while (base < total && acked[base]) base++;
                }
            } catch (SocketTimeoutException e) {
                System.out.println("--- Timeout! Resending ONLY missing frames ---");
            }
        }

        byte[] done = "DONE".getBytes();
        ds.send(new DatagramPacket(done, done.length, ip, 3333));
        System.out.println("All frames sent successfully!");
        ds.close();
    }
}