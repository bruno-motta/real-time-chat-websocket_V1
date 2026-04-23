package com.github.brunomotta.realTimeChatWebSocket.config;

public class Server {

    public static void main(String[] args) {
        int port = 8080;

        ServerWebSocket serverWebSocket = new ServerWebSocket(port);
        serverWebSocket.start();
        System.out.println("Servidor Web Socket inciado na porta " + port);
    }
}
