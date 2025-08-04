package lesson03;

class Parent {
    // 생성자
    public Parent(String msg) {
        System.out.println("부모 생성자 : " +msg);
    }
}

class Child extends Parent {
    public Child() {
        // 부모 생성자를 super로 직접 호출
        super("apple");
        System.out.println("자식 생성자");
    }
}

public class Ex06_Main {
    public static void main(String[] args) {
        Child child = new Child();
    }
}

