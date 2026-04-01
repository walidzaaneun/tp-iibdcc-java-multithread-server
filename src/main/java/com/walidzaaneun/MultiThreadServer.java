package com.walidzaaneun;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MultiThreadServer {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(5000);
        System.out.println("serveur lancé");

        ExecutorService executorService = Executors.newFixedThreadPool(5);
        while (true) {
            Socket clientSocket = serverSocket.accept();
            String clientIp = clientSocket.getInetAddress().getHostAddress();
            System.out.println("client connecté : "+clientIp);
            executorService.submit(new ClientHandler(clientSocket,clientIp));
        }



        //ExecutorService executorService = Executors.newFixedThreadPool(3);
    }
}
