package lesson05;

abstract class Ex01_Animal {
    String name;

    public Ex01_Animal(String name) {
        this.name = name;
    }

    abstract void sound();

    void sleep(){
        System.out.println(name+"이(가) 잠을 잡니다.");
    }
}

class Dog extends Ex01_Animal {
    public Dog(String name) {
        super(name);
    }

    // 무조건 추상 메서드를 반드시 오버라이딩해서 구현해주어야 한다.
    @Override
    void sound() {
        System.out.println(name+"이(가) 멍멍 짖습니다.");
    }
    void eat(){
        System.out.println(name+"이(가) 먹습니다.");
    }
}
public class Ex01_Main {
    public static void main(String[] args) {
        // 추상 클래스는 객체생성 불가함
        // Animal animal = new Dog("<UNK>");
        Dog dog = new Dog("루시");
        dog.sound();
        dog.sleep();
        dog.eat();

        // 다형성을 가짐
        Ex01_Animal dog2 = new Dog("현지");
        dog2.sound();
        dog2.sleep();
        // dog2.eat()
    }
}
