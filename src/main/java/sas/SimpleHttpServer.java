package sas;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class SimpleHttpServer {

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(8080);
        System.out.println("Server started on port 8080");

        while (true) {
            Socket socket = serverSocket.accept();
            new Thread(() -> handleClient(socket)).start();
        }
    }

    private static void handleClient(Socket socket) {
        try (
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                BufferedWriter writer = new BufferedWriter(
                        new OutputStreamWriter(socket.getOutputStream()))
        ) {
            String line;
            while (!(line = reader.readLine()).isEmpty()) {
                System.out.println(line);
            }

            String responseBody = "Hello from Simple Server";

            writer.write("HTTP/1.1 200 OK\r\n");
            writer.write("Content-Type: text/plain\r\n");
            writer.write("Content-Length: " + responseBody.length() + "\r\n");
            writer.write("\r\n");
            writer.write(responseBody);
            writer.flush();

            socket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
