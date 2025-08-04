package lesson03;

class Person {
    String name;
    public Person(String name) {
        this.name = name;
    }
    public void greet(){
        System.out.println("안녕하세요, 저는 " + name + "입니다.");
    }
}

class Student extends Person {
    String school;
    public Student(String name, String school) {
        super(name);
        this.school = school;
    }

    // alt+insert --> ctrl + O
    // 부모 한번 호출한 후 자식 호출
    @Override
    public void greet() {
        super.greet();
        System.out.println("학교는"+school+"입니다.");
    }
}

public class Ex07_Main {
    public static void main(String[] args) {
        // 부모 객체
        Person person = new Person("김사과");
        person.greet();

        // 자식 객체
        Student student = new Student("반하나", "코리아");
        student.greet();

    }
}
