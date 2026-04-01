package com.walidzaaneun;

import java.io.*;
import java.net.Socket;
import java.time.LocalDateTime;
import java.util.Date;

public class ClientHandler implements Runnable{

    Socket clientSocket;
    String clientIp;
    public ClientHandler(Socket clienSocket,String clientIp){
        this.clientSocket = clienSocket;
        this.clientIp = clientIp;
    }

    @Override
    public void run() {
        System.out.println("Thread " + Thread.currentThread().getName() + " traite le client "+clientIp);
        try {
            InputStream is = clientSocket.getInputStream();
            OutputStream os = clientSocket.getOutputStream();
            InputStreamReader isr = new InputStreamReader(is);
            BufferedReader bir = new BufferedReader(isr);
            PrintWriter pw = new PrintWriter(os,true);

            String msg;
            do {
                pw.printf("Votre Message : ");
                msg = bir.readLine();
                System.out.println("Message reçu client "+clientIp+" : "+msg);
                pw.println(MsgResponse(msg));
            } while (!msg.equalsIgnoreCase("bye"));
            clientSocket.close();
            System.out.println("client "+clientIp+" deconnecté");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public String MsgResponse(String msg) {
        return switch (msg.toLowerCase()) {
            case "hello" -> "Bonjour Client!";
            case "time" -> LocalDateTime.now().toString();
            case "bye" -> "Connexion fermée";
            default -> "Message reçu : "+msg;
        };
    }
}
