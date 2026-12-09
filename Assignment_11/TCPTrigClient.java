import java.net.*;
import java.io.*;
import java.util.*;

public class  TCPTrigClient  {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 3333);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter angle in degrees: ");
        double degree = sc.nextDouble();

        System.out.println("1. sin");
        System.out.println("2. cos");
        System.out.println("3. tan");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        String op = "";

        switch(choice) {
            case 1:
                op = "sin";
                break;

            case 2:
                op = "cos";
                break;

            case 3:
                op = "tan";
                break;
        }

        out.println(degree);
        out.println(op);

        String result = in.readLine();

        System.out.println(result);

        in.close();
        out.close();
        s.close();
    }
}
