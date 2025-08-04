package lesson03;

class Ex05_Animal {
    public void eat(){
        System.out.println("먹는다.");
    }
}

class Ex05_Dog extends Ex05_Animal {
    public void bark(){
        System.out.println("멍멍 짖는다.");
    }
}

public class Ex05_Main {
    public static void main(String[] args) {
        Ex05_Dog dog = new Ex05_Dog();
        dog.eat();
        dog.bark();
    }
}

