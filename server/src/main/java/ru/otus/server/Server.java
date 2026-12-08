package ru.otus.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Server {

    private final int port;
    private final List<ClientHandler> clients;
    private final AuthenticatedProvider authenticatedProvider;

    public Server(int port) {
        this.port = port;
        this.clients = new CopyOnWriteArrayList<>();
        this.authenticatedProvider = new InMemoryAuthenticatedProvider(this);
    }

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server started. port: " + port);
            while (true) {
                Socket socket = serverSocket.accept();
                subscribe(new ClientHandler(socket, this));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void subscribe(ClientHandler clientHandler) {
        clients.add(clientHandler);
    }

    public void unsubscribe(ClientHandler clientHandler) {
        System.out.println("Client disconnected, username: " + clientHandler.getUser());
        clients.remove(clientHandler);
    }

    public void broadcastMessage(String username, String message) {
        String msg = String.format("[%s]: %s", username, message);
        for (ClientHandler c : clients) {
            c.sendMsg(msg);
        }
    }

    public void toUserMessage(String from, String to, String message) {
        String msg = String.format("[%s]: %s", from, message);
        List<ClientHandler> clientHandlerList = clients.stream().filter(c -> c.getUser().equals(to)).toList();
        for (ClientHandler c : clientHandlerList) {
            c.sendMsg(msg);
        }
    }

    public boolean isUsernameBusy(String username){
        for (ClientHandler c : clients) {
            if (c.getUser().equals(username)){
                return true;
            }
        }
        return false;
    }

    public AuthenticatedProvider getAuthenticatedProvider() {
        return authenticatedProvider;
    }
}
