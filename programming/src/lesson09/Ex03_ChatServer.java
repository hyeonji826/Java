package lesson09;
// 서버 역할

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Ex03_ChatServer {
    private static final int PORT = 12345;
    // concurrentHashMap : thread에서 안전하게 동작하는 자료구조
    static final Set<Ex03_ClientHandler> clients = ConcurrentHashMap.newKeySet();
    static final Map<String,Set<Ex03_ClientHandler>> rooms = new ConcurrentHashMap<>();


    public static void main(String[] args) {
        System.out.println("채팅 서버 시작...");
        try(ServerSocket serverSocket = new ServerSocket(PORT)) {
            while(true) {
                Socket socket = serverSocket.accept();
                System.out.println("클라이언트 연결됨: "+socket.getInetAddress());
                // 핸들러 객체 생성 + socket
                Ex03_ClientHandler handler = new Ex03_ClientHandler(socket);
                // 사용자 한명 추가
                clients.add(handler);
                // 사용자가 활동
                new Thread(handler).start();
            }
        }catch(IOException e){
            e.printStackTrace();
        }
    }
    // (전역 브로드캐스트)
    public static void broadcast(String message,Ex03_ClientHandler sender){
        for (Ex03_ClientHandler client : clients) {
            if (client != sender) {
                client.sendMessage(message);
            }
        }
    }

    // 방 단위 브로드캐스트
    public static void broadcast(String room,String message,Ex03_ClientHandler sender){
        Set<Ex03_ClientHandler> members = rooms.get(room);
        if(members != null){
            for(Ex03_ClientHandler client : members){
                if(client != sender){
                    client.sendMessage(message);
                }
            }
        }
    }

    public static void removeClient(Ex03_ClientHandler client){
        clients.remove(client);

    }
}
