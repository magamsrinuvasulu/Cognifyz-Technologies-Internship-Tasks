import java.io.*;
import java.net.*;
public class ChatClient{

    public static void main(String[] args) {

        try {
            Socket socket = new Socket("localhost", 5000);

            System.out.println("Connected to Chat Server!");

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(System.in));

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            // Receive messages
            new Thread(() -> {
                try {
                    String msg;

                    while ((msg = in.readLine()) != null) {
                        System.out.println(msg);
                    }

                } catch (Exception e) {
                    System.out.println("Connection Closed");
                }
            }).start();

            // Send messages
            String message;

            while ((message = input.readLine()) != null) {

                out.println(message);
            }

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}