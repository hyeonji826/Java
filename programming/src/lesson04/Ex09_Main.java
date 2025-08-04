package lesson04;

class Calculator {
    public static int add(int a, int b) {
        return a + b;
    }
}

public class Ex09_Main {
    public static void main(String[] args) {
        int result = Calculator.add(5, 3);
        System.out.println("결과: " + result);

    }
}
