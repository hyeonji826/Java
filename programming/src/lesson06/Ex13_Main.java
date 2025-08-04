package lesson06;
// method Generic

class Printer {
    public <T> void print(T item) {
        System.out.println("출력 :" + item);
    }
}

public class Ex13_Main {
    public static void main(String[] args) {
        // 객체 생성
        Printer printer = new Printer();
        printer.print("하이");
        printer.print(123);
        printer.print(3.14);
        printer.print(true);
    }
}
