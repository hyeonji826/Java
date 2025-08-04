package lesson08;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Ex02_Main {
    public static void main(String[] args) {
        try (
                FileInputStream fis = new FileInputStream("./Input.txt");
                FileOutputStream fos = new FileOutputStream("./Output.txt");
        ) {
            int data;
            while ((data = fis.read()) != -1) {
                fos.write(data);
            }
            System.out.println("파일 복사 완료(바이트 스트림)");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}