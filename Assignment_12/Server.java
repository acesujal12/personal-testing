
import java.net.*;
import java.io.*;

public class Server {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(3333);
        System.out.println("Waiting for client...");

        Socket s = ss.accept();
        System.out.println("Client connected!");

        InputStream in = s.getInputStream();

        FileOutputStream fout = new FileOutputStream("received.mp4");

        byte[] buffer = new byte[4096];
        int bytes;

        while((bytes = in.read(buffer)) != -1) {
            fout.write(buffer, 0, bytes);
        }

        System.out.println("Video file received successfully!");

        fout.close();
        s.close();
        ss.close();
    }
}
