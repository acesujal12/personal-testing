import java.io.*;
import java.net.*;

public class TCPCalculatorServer {
    public static void main(String[] args) throws Exception {
        ServerSocket serverSocket = new ServerSocket(5000);
        Socket socket = serverSocket.accept();

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        // Read operands and operator sent from client
        double num1 = Double.parseDouble(in.readLine());
        String operator = in.readLine();
        double num2 = Double.parseDouble(in.readLine());

        double result = 0;

        // Execute computation
        if (operator == "+") {
            result = num1 + num2;
        } else if (operator == "-") {
            result = num1 - num2;
        } else if (operator == "*") {
            result = num1 * num2;
        } else if (operator == "/") {
            if (num2 == 0) {
                out.println("Error: Division by zero!");
                socket.close();
                serverSocket.close();
            } else {
                result = num1 / num2;
            }
        } 

        // Return result or error message to client
        
        out.println("Result: " + result);
        System.out.println("Calculation done: " + num1 + " " + operator + " " + num2 + " = " + result);

        socket.close();
        serverSocket.close();
    }
}

