package lesson01;

import java.util.Scanner;

public class Ex05_Scanner {
    public static void main(String[] args) {
        // println : 한줄을 내려서 출력함
        // print : 바로 뒤에서 출력함
        Scanner sc = new Scanner(System.in);
        System.out.print("이름을 입력하세요:");
        String name = sc.nextLine();        // 만약 숫자형 --> 문자형 하려면 사이에 sc.nextLine()을 삽입해야한다.
        System.out.print("나이를 입력하세요: ");
        int age = sc.nextInt();
        System.out.print("안녕하세요,"+name+"님! 당신의 나이는 " + age+ "입니다.");
        sc.close();
    }
}
