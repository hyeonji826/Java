package lesson09;

import java.io.*;
import java.net.Socket;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Ex03_ClientHandler implements Runnable {
    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;
    private String nick;
    private String room = "Lobby";

    public Ex03_ClientHandler(Socket socket) {
        this.socket = socket;
        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
            out.println("서버에 연결되었습니다. 닉네임을 입력하세요: ");
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public void sendMessage(String msg){
        out.println(msg);
    }

    private File getUniqueFile(String baseName){
        File file = new File("server_" + baseName);
        int count = 1;
        while(file.exists()){
            String name = baseName;
            int dotIndex = name.lastIndexOf(".");
            if(dotIndex != -1){
                name = name.substring(0, dotIndex) +"(" + count + ")" + name.substring(dotIndex);
            }else{
                name = name + "(" + count + ")";
            }
            file = new File("server_" + name);
            count++;
        }
        return file;
    }

    private void receiveFile(String fileName){
        try{
            DataInputStream dis = new DataInputStream(socket.getInputStream());

            long fileSize = dis.readLong();
            File file = getUniqueFile(fileName);
            FileOutputStream fos = new FileOutputStream(file);

            byte[] buffer = new byte[4096];
            long totalRead = 0;
            int read, percent = 0;

            System.out.println("파일 수신 시작: "+ file.getName()+"("+fileSize + "bytes");

            while(totalRead < fileSize && (read = dis.read(buffer)) != -1){
                fos.write(buffer, 0, read);
                totalRead += read;
                int newPercent = (int)(totalRead * 100.0 / fileSize);
                if(newPercent > percent){
                    percent = newPercent;
                    System.out.println("/r서버 수신 진행률: " + percent + fileSize);
                }
            };
            System.out.println("\n파일 저장 완료: "+file.getName());
            fos.close();
            Ex03_ChatServer.broadcast("파일 ["+file.getName()+"] 수신 완료",this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        try {
            // 닉네임 등록
            nick = in.readLine();
            // 기본 방 입장
            Ex03_ChatServer.rooms.computeIfAbsent(room,k -> ConcurrentHashMap.newKeySet()).add(this);
            Ex03_ChatServer.broadcast(room,nick + "님이 입장하셨습니다.",this);
            out.println("[방]"+room);

            String name = in.readLine();
            Ex03_ChatServer.broadcast(name + "님이 입장하셨습니다.", this);

            String message;
            while ((message = in.readLine()) != null){
                if (message.startsWith("/file ")) {
                    String fileName = message.substring(6);
                    receiveFile(fileName);
                    continue;
                } else if (message.startsWith("/pm ")) {
                    String[] parts = message.split(" ", 3);
                    if (parts.length >= 3) {
                        String targetNick = parts[1];
                        String msg = parts[2];
                        boolean found = false;
                        for (Ex03_ClientHandler client : Ex03_ChatServer.clients) {
                            if (client.nick.equals(targetNick)) {
                                client.sendMessage("(귓속말) " + nick + ": " + msg);
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            out.println("사용자 [" + targetNick + "] 를 찾을 수 없습니다.");
                        }
                    } else {
                        out.println("사용법: /pm <대상닉네임> <메시지>");
                    }
                    continue;
                } else if (message.startsWith("/join ")) {
                    String newRoom = message.substring(6).trim();
                    if (!newRoom.isEmpty()) {
                        // 이전 방에서 나가기
                        Set<Ex03_ClientHandler> prev = Ex03_ChatServer.rooms.get(room);
                        if (prev != null) prev.remove(this);
                        // 새 방에 입장
                        Ex03_ChatServer.rooms.computeIfAbsent(newRoom, k -> ConcurrentHashMap.newKeySet()).add(this);
                        room = newRoom;
                        out.println("[방 이동] " + room);
                        Ex03_ChatServer.broadcast(room, nick + "님이 입장하셨습니다.", this);
                    } else {
                        out.println("사용법: /join <방이름>");
                    }
                    continue;
                } else if (message.equalsIgnoreCase("exit")) {
                    break;
                } else {
                    Ex03_ChatServer.broadcast(room, nick + ": " + message, this);
                }
            }
            out.println("채팅을 종료합니다.");
        }catch (IOException e){
            e.printStackTrace();
        }finally {
                Ex03_ChatServer.removeClient(this);
            try {
                socket.close();
            }catch (IOException e){
                e.printStackTrace();
            }
        }
    }
}