package lesson01;

public class Ex02_DataType {
    // 함수(method) 역할
    public static void main(String[] args) {
        int age = 20;  // 정수형
        double height = 160.5;  // 실수형
        char grade = 'A';   // 문자형
        boolean isStudent = true;   // 논리형
        String name = "김사과";    // 문자열(참조형)
        // String name = new String("김사과");
        // 문자 : 한글자  // 문자열 : 문자가 배열로 저장된 것

        System.out.println("이름:" + name);
        System.out.println("나이:" + age);
        System.out.println("키:" + height);
        System.out.println("학점:" + grade);
        System.out.println("학생 여부:" + isStudent);
        // ctrl + D --> 아래줄에 글 복사
        // ctrl + L --> 줄 정리
    }
}
