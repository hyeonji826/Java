package lesson04;

// static은 메모리에 먼저 올라가고, 모든 객체가 공용해서 사용함
class Ex08_Car {
    static int count =0;
    public Ex08_Car(){
        count++;
    }
}

public class Ex08_Main {
    public static void main(String[] args) {
        new Ex08_Car();
        new Ex08_Car();
        new Ex08_Car();
        // 객체를 생성해서 사용하는 것이 아니기 때문에 클래스에 직접 접근
        System.out.println("총 생성된 자동차 수 :"+Ex08_Car.count);
    }
}
