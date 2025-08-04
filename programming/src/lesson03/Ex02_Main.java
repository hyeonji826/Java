package lesson03;

// 같은 패키지 안에 들어가있기 때문에 불러서 쓸 수 있음 = 파일을 나눠서 연동 가능
public class Ex02_Main {
    public static void main(String[] args) {
        Ex02_Dog dog1 = new Ex02_Dog();
        // 객체 접근
        dog1.name =  "루시";
        dog1.age = 15;

        // 메서드
        dog1.introduce();
        dog1.bark();

        // 다른 객체 생성
        Ex02_Dog dog2 = new Ex02_Dog();
        dog2.name =  "뽀미";
        dog2.age = 8;
        dog2.introduce();
        dog2.bark();
    }
}
