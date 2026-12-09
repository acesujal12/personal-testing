
import java.net.*;
import java.io.*;
import java.util.*;

public class Client {
    public static void main(String[] args) throws Exception {

        DatagramSocket ds = new DatagramSocket();

        InetAddress ip = InetAddress.getByName("localhost");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter filename: ");
        String filename = sc.nextLine();

        String ext = filename.substring(filename.lastIndexOf("."));

        if(!ext.equals(".java") && !ext.equals(".sh") &&
           !ext.equals(".txt") && !ext.equals(".mp3") &&
           !ext.equals(".mp4")) {

            System.out.println("Invalid file format!");
            ds.close();
            return;
        }

        FileInputStream fin = new FileInputStream(filename);

        // Send filename
        byte[] name = filename.getBytes();

        DatagramPacket dp = new DatagramPacket(
            name, name.length, ip, 3333);

        ds.send(dp);

        // Send file data
        byte[] buffer = new byte[1024];
        int bytes;

        while((bytes = fin.read(buffer)) != -1) {

            dp = new DatagramPacket(
                buffer, bytes, ip, 3333);

            ds.send(dp);
        }

        // Send empty packet to indicate end
        dp = new DatagramPacket(
            new byte[0], 0, ip, 3333);

        ds.send(dp);

        System.out.println("File sent successfully!");

        fin.close();
        ds.close();
    }
}
