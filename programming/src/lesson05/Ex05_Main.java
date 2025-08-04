package lesson05;

interface Cleaner {
    // 추상 메소드
    void clean();
}
interface Cooker {
    void cook();
}
interface Singer {
    void sing();
}
interface Dancer {
    void dance();
}

// 추상 클래스 상속받아야함
abstract class Robot {
    String modelName;

    public Robot(String modelName) {
        this.modelName = modelName;
    }
    // 일반 메소드
    public void identify(){
        System.out.println("안녕하세요 ! 저는 "+ modelName+"로봇입니다.");
    }
}

class MultiRobot extends Robot implements Cleaner , Cooker, Singer, Dancer {
    public MultiRobot(String modelName) {
        super(modelName);
    }

    @Override
    public void clean() {
        System.out.println("["+modelName+"] 청소를 시작합니다");
    }

    @Override
    public void cook() {
        System.out.println("["+modelName+"] 요리를 시작합니다");
    }

    @Override
    public void dance() {
        System.out.println("["+modelName+"] 멋지게 춤를 춥니다");
    }

    @Override
    public void sing() {
        System.out.println("["+modelName+"] 노래를 부릅니다");
    }
}


public class Ex05_Main {
    public static void performFunction(Cleaner cleaner) {
        cleaner.clean();
    }
    public static void performFunction(Cooker cooker) {
        cooker.cook();
    }
    public static void performFunction(Singer singer) {
        singer.sing();
    }
    public static void performFunction(Dancer dancer) {
        dancer.dance();
    }


    public static void main(String[] args) {
        MultiRobot robot = new MultiRobot("Robo-X");
        robot.identify();
        robot.clean();
        robot.cook();
        robot.dance();
        robot.sing();


        // 다형성 활용 : 기능별 인터페이스
        performFunction((Cleaner) robot);
        performFunction((Cooker) robot);
        performFunction((Singer) robot);
        performFunction((Dancer) robot);
    }
}




















