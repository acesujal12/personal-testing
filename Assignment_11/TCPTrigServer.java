
import java.net.*;
import java.io.*;

public class TCPTrigServer {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(3333);
        System.out.println("Waiting for client...");

        Socket s = ss.accept();
        System.out.println("Client connected!");

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        double degree = Double.parseDouble(in.readLine());
        String op = in.readLine();

        double radian = Math.toRadians(degree);
        double result = 0;

        switch(op) {
            case "sin":
                result = Math.sin(radian);
                break;

            case "cos":
                result = Math.cos(radian);
                break;

            case "tan":
                if(Math.abs(Math.cos(radian)) < 1e-10) {
                    out.println("Undefined");
                    s.close();
                    ss.close();
                    return;
                }
                result = Math.tan(radian);
                break;
        }

        out.println("Result = " + result);

        in.close();
        out.close();
        s.close();
        ss.close();
    }
}
