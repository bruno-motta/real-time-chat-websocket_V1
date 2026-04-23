package com.github.brunomotta.realTimeChatWebSocket.config;

import org.java_websocket.WebSocket;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.server.WebSocketServer;

import java.net.InetSocketAddress;
import java.util.concurrent.ConcurrentHashMap;

public class ServerWebSocket extends WebSocketServer {

    private ConcurrentHashMap<WebSocket, String> clients = new ConcurrentHashMap<>();

    public ServerWebSocket(int port){
        super(new InetSocketAddress(port));
    }

    @Override
    public void onOpen(WebSocket webSocket, ClientHandshake clientHandshake) {
        clients.put(webSocket, "");
        System.out.println("Nova conexão de " + webSocket.getRemoteSocketAddress().getAddress().getHostName());
    }

    @Override
    public void onClose(WebSocket webSocket, int i, String s, boolean b) {
        clients.remove(webSocket);
        System.out.println("Conexão encerrada para " + webSocket.getRemoteSocketAddress().getAddress().getHostName());
    }

    @Override
    public void onMessage(WebSocket webSocket, String message) {
        System.out.println("Messagem recebida de " + message);
        webSocket.send("Servidor recebeu: " + message);
    }

    @Override
    public void onError(WebSocket webSocket, Exception exception) {
        System.out.println("Erro na conexão do " + exception.getMessage());
    }

    @Override
    public void onStart() {
        System.out.println("Servidor inciado  na porta: " + getPort());
    }
}
