package lesson04;

class  Singleton{
    // 객체를 만들면서 변수에 저장, 타 클래스에서 접근 X, 수정 X
    private static final Singleton instance = new Singleton();

    private Singleton() {
        // db 연결하는 객체를 여기에 넣음
        System.out.println("싱글톤 객체 생성됨");
    }
    public static Singleton getInstance(){
        return instance;
    }
     public void printMessage(){
         System.out.println("싱글톤 패턴으로 실행 중입니다.");
     }
}

public class Ex12_Main {
    public static void main(String[] args) {
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();  // s1과 같은 객체로 공유함
        s1.printMessage();
        System.out.println(s1 ==s2);    // true
    }
}
