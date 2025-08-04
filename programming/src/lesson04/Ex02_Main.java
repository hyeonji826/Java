package lesson04;

class Animal {
    public void sound(){
        System.out.println("동물이 소리를 냅니다.");
    }
}

class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("멍멍!");
    }
    public void wagTail(){
        System.out.println("꼬리를 흔듭니다.");
    }
}

public class Ex02_Main {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.sound();
        dog.wagTail();
        // 부모의 형태로 바꾸더라도 오버라이드된 형태라면 자식 메소드 형태가 호출됨
        // 업캐스팅
        Animal animal = dog;
        animal.sound();
        // animal.wagTail() --> 형태가 부모이기때문에 안됨

        // 다운캐스팅
        Dog dog2 = (Dog) animal;
        dog2.wagTail();
        dog2.sound();
    }
}
