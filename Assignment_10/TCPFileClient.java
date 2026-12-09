// Author: Sujal Neelesh Patil
// Assignment 10 (Part B): TCP Berkeley Socket Primitives - File Transfer (Client)
// Language: Java

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class TCPFileClient {

    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("localhost", 5000);

        OutputStream out = socket.getOutputStream();

        FileInputStream fin = new FileInputStream("sample.txt");

        int ch;

        while((ch = fin.read()) != -1) {
            out.write(ch);
        }

        System.out.println("File Sent Successfully!");

        fin.close();
        out.close();
        socket.close();
    }
    
}

