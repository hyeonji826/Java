package lesson09;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Ex01_Server_Main {
    public static void main(String[] args) {
        int port = 12345;

        try(ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("서버 대기 중...");
            // 클라이언트가 대기하는 메소드
            Socket clientSocket = serverSocket.accept();
            System.out.println("클라이언트 연결됨: "+clientSocket.getInetAddress());
            // Buffer : 하드웨어에 있는 기술 중 하나로 저장할 수 있는 또다른 메모리 공강
            //        : 버퍼에 데이터가 안정적으로 쌓이게 되면 사용자에게 전송 즉, 임시저장느낌
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            // autoFlush : 자동으로 클라이언트 쪽으로 나가는 기능, buffer --> flush
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(),true);

            String inpiut  = in.readLine();
            System.out.println("클라이언트로부터 받은 메세지: "+inpiut);

            // 받자마자 바로 전송
            out.println(inpiut);
            clientSocket.close();
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
