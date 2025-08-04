package lesson03;

public class Ex03_Person {
    String name;
    int age;

    // 생성자. Constructor
    public Ex03_Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
// 하나의 파일에는 하나의 퍼블릭 클래스만 만들 수 있다.
// 클래스 생성
class Ex03_Main {
    public static void main(String[] args) {
        Ex03_Person person = new Ex03_Person("김사과", 20);
        System.out.println(person.name+","+person.age);
    }
}
