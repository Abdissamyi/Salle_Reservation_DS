package main.java.network;

import java.net.*;
import java.io.*;

public class ReservationClient implements Closeable {
    private static final String HOST = "localhost";
    private static final int PORT = 5000;
    private static final int TIMEOUT_MILLIS = 10000;

    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream in;

    public ReservationClient() throws IOException {
        socket = new Socket();
        socket.connect(new InetSocketAddress(HOST, PORT), TIMEOUT_MILLIS);
        socket.setSoTimeout(TIMEOUT_MILLIS);
        out = new ObjectOutputStream(socket.getOutputStream());
        in = new ObjectInputStream(socket.getInputStream());
    }

    public synchronized Response send(Request r) throws IOException, ClassNotFoundException {
        out.writeObject(r);
        out.flush();
        return (Response) in.readObject();
    }

    public void close() throws IOException {
        socket.close();
    }
}
