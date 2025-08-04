class Animal {
    String name;

    public Animal(String name) {
        this.name = name;
    }

    public void eat() {
        System.out.println(name + "가 먹습니다.");
    }

    public final void sleep() {
        System.out.println(name + "는 조용히 잠듭니다. (이건 반드시 이 방식으로!)");
    }

    public void speak() {
        System.out.println(name + "가 소리를 냅니다.");
    }
}

// 자식 클래스
class Dog extends Animal {

    public Dog(String name) {
        super(name);
    }

    // 오버라이딩: speak() 메서드를 개성 있게 변경
    @Override
    public void speak() {
        System.out.println(name + "가 멍멍 짖습니다!");
    }

    // 오버로딩: bark() 여러 버전
    public void bark() {
        System.out.println("멍멍!");
    }

    public void bark(String target) {
        System.out.println(target + "를 보고 멍멍!");
    }

    public void bark(int times) {
        for (int i = 0; i < times; i++) {
            System.out.print("멍!");
        }
        System.out.println();
    }
}

public class Ex08_Main {
    public static void main(String[] args) {
        Dog Lucy = new Dog("루시");
        Lucy.eat();
        Lucy.sleep();
        Lucy.speak();
        Lucy.bark();
        Lucy.bark("택배 아저씨");
        Lucy.bark(3);
    }
}