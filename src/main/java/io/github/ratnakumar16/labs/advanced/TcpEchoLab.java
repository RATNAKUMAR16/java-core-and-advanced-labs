package io.github.ratnakumar16.labs.advanced;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public final class TcpEchoLab {
    public static String echoRoundTrip(String message) throws IOException {
        try (ServerSocket server = new ServerSocket(0, 1, InetAddress.getLoopbackAddress())) {
            int port = server.getLocalPort();
            Thread serverThread = new Thread(() -> {
                try (Socket client = server.accept();
                     BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream(), StandardCharsets.UTF_8));
                     PrintWriter out = new PrintWriter(new OutputStreamWriter(client.getOutputStream(), StandardCharsets.UTF_8), true)) {
                    String line = in.readLine();
                    out.println("ECHO:" + line);
                } catch (IOException ignored) { }
            });
            serverThread.start();
            try (Socket socket = new Socket(InetAddress.getLoopbackAddress(), port);
                 PrintWriter out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
                 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8))) {
                out.println(message);
                return in.readLine();
            }
        }
    }
}
