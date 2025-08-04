package lesson05;

interface Ex04_Animal {
    // public static final int num = 10 이랑 같음
    int num = 10;

    void sound();
    void move();
}
class Ex04_Dog implements Ex04_Animal {
    @Override
    public void sound() {
        System.out.println("멍멍!");
    }

    @Override
    public void move() {
        System.out.println("개가 네 발로 뜁니다!");
    }
}

class Ex04_Bird implements  Ex04_Animal {
    @Override
    public void sound() {
        System.out.println("짹짹");
    }

    @Override
    public void move() {
        System.out.println("새가 날아갑니다.");
    }
}

public class Ex04_Main {
    public static void main(String[] args) {
        // 앞은 데이터 타입(=자료형, =저장되는 범위?) 뒤에는 생성자 호출 클래스
        Ex04_Animal dog = new Ex04_Dog();
        Ex04_Animal bird = new Ex04_Bird();

        bird.sound();
        bird.move();
        dog.sound();
        dog.move();
    }
}
