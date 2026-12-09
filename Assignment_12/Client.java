
import java.net.*;
import java.io.*;

public class Client {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 3333);

        String filename = "song.mp3";

        if(!filename.endsWith(".mp3")) {
            System.out.println("Invalid file! Only MP3 allowed.");
            return;
        }

        FileInputStream fin = new FileInputStream(filename);

        OutputStream out = s.getOutputStream();

        byte[] buffer = new byte[4096];
        int bytes;

        while((bytes = fin.read(buffer)) != -1) {
            out.write(buffer, 0, bytes);
        }

        System.out.println("Audio file sent successfully!");

        fin.close();
        s.close();
    }
}
