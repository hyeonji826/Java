package lesson01;

public class Ex03_TypeCasting {
    public static void main(String[] args) {
        // int(4바이트) --> double(8바이트)
        int score = 90;
        double average = score;
        System.out.println("자동 형 변환 결과 : "+ average);

        // double(8바이트) --> int(4바이트)
        double pi = 3.1459;
        int truncatedPi = (int) pi;
        System.out.println("강제 형 변환 결과 : " + truncatedPi);

        // char(2바이트) --> int(4바이트)
        char grade = 'A';
        int gradeCode = grade;
        System.out.println("문자 A의 유니코드 값 : " + gradeCode);

        // int(4바이트) --> char(2바이트)
        int code = 66;
        char letter = (char) code;
        System.out.println("유니코드 66에 해당하는 문자 : " + letter);
    }
}
