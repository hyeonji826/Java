package lesson09;
// 서버 역할

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Ex02_ChatServer {
    private static final int PORT = 12345;
    // concurrentHashMap : thread에서 안전하게 동작하는 자료구조
    private static final Set<Ex02_ClientHandler> clients = ConcurrentHashMap.newKeySet();

    public static void main(String[] args) {
        System.out.println("채팅 서버 시작...");
        try(ServerSocket serverSocket = new ServerSocket(PORT)) {
            while(true) {
                Socket socket = serverSocket.accept();
                System.out.println("클라이언트 연결됨: "+socket.getInetAddress());
                // 핸들러 객체 생성 + socket
                Ex02_ClientHandler handler = new Ex02_ClientHandler(socket);
                // 사용자 한명 추가
                clients.add(handler);
                // 사용자가 활동
                new Thread(handler).start();
            }
        }catch(IOException e){
            e.printStackTrace();
        }
    }
    // (채팅글, 보낸이 )
    public static void broadcast(String message,Ex02_ClientHandler sender){
        for(Ex02_ClientHandler client : clients){
            // 남들에게만 보내는
            if(client !=sender){
                // sendMessage 는 핸들러 안에서 생성하면 됨.
                client.sendMessage(message);
            }
        }
    }

    public static void removeClient(Ex02_ClientHandler client){
        clients.remove(client);

    }
}
