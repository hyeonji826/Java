package lesson01;

public class Ex04_FloatLong {
    public static void main(String[] args) {
        // float(4바이트) > long(8바이트)  왜? float는 실수형이고 long은 정수형이므로 값을 표현할 수 있는 범위가 더 크기 때문에
        long bigNumber = 1000000000L;
        float converted = bigNumber;
        System.out.println("long --> float 변환 : " + converted);

        float pi = 3.14159f;
        long piToLong = (long) pi;
        System.out.println("float --> long 변환 : " + piToLong);
    }
}
