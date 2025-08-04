package lesson04;

class Config {
    static int maxUsers;
    // static 블록
    static {
        // 초기화(= 초기값)
        // 나중에 새로운 객체를 생성하더라도 한번만 실행되기 때문에 객체생성 전에 실행하면 이후에 나오지 않는다.
        maxUsers = 100;
        System.out.println("Config 클래스가 로딩되면서 초기화됨!");
    }
}

public class Ex10_Main {
    public static void main(String[] args) {
        System.out.println("최대 사용자 수"+ Config.maxUsers);
    }
}
