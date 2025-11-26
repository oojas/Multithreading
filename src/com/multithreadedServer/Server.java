package com.multithreadedServer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Server {
    public static void main(String[] args) throws ExecutionException, InterruptedException, IOException {
       Server server=new Server();
       server.runMultiServer();
    }

    private  void runMultiServer() throws InterruptedException, ExecutionException, IOException {
        ExecutorService executorService= Executors.newFixedThreadPool(10);
        int port=8090;
        ServerSocket socket=new ServerSocket(port);
        System.out.println("Server started on port "+port);
        socket.setSoTimeout(60000);
        while(true){
            Socket acceptedConn=socket.accept();
            System.out.println("Connection accepted from "+acceptedConn.getRemoteSocketAddress());
            executorService.submit(()->{
                handleClient(acceptedConn);
            });
        }
    }
    public void handleClient(Socket acceptedConn){
            try {
                    PrintWriter fromServer=new PrintWriter(acceptedConn.getOutputStream());
                    BufferedReader toServer=new BufferedReader(new InputStreamReader(acceptedConn.getInputStream()));
                    fromServer.println("Hello From Server");
                    fromServer.close();
                    toServer.close();
                    acceptedConn.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
    }

}
