
import java.net.*;
import java.io.*;

public class Server {
    public static void main(String[] args) throws Exception {

        DatagramSocket ds = new DatagramSocket(3333);

        System.out.println("Waiting for file...");

        byte[] buffer = new byte[1024];

        // Receive filename
        DatagramPacket dp = new DatagramPacket(buffer, buffer.length);
        ds.receive(dp);

        String filename = new String(
            dp.getData(), 0, dp.getLength());

        String ext = filename.substring(filename.lastIndexOf("."));

        if(!ext.equals(".java") && !ext.equals(".sh") &&
           !ext.equals(".txt") && !ext.equals(".mp3") &&
           !ext.equals(".mp4")) {

            System.out.println("Invalid file format!");
            ds.close();
            return;
        }

        FileOutputStream fout = new FileOutputStream("received_" + filename);

        System.out.println("Receiving: " + filename);

        // Receive file data
        while(true) {

            dp = new DatagramPacket(buffer, buffer.length);
            ds.receive(dp);

            if(dp.getLength() == 0) {
                break;
            }

            fout.write(dp.getData(), 0, dp.getLength());
        }

        System.out.println("File received successfully!");

        fout.close();
        ds.close();
    }
}
