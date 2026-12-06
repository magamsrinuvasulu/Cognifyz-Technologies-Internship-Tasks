import java.io.*;
import java.net.*;
import java.util.*;
public class ChatServer{

    static Set<PrintWriter> clients =
            Collections.synchronizedSet(new HashSet<>());

    public static void main(String[] args) {

        try {
            ServerSocket server = new ServerSocket(5000);

            System.out.println("Chat Server Started...");

            while (true) {

                Socket socket = server.accept();

                System.out.println("Client Connected!");

                new Thread(() -> handleClient(socket)).start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void handleClient(Socket socket) {

        try {
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            clients.add(out);

            String message;

            while ((message = in.readLine()) != null) {

                System.out.println("Message: " + message);

                synchronized (clients) {
                    for (PrintWriter client : clients) {
                        client.println(message);
                    }
                }
            }

            clients.remove(out);
            socket.close();

        } catch (Exception e) {
            System.out.println("Client Disconnected");
        }
    }
}