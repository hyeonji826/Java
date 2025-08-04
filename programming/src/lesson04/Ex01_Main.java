package lesson04;

class Person{
    String name;
    int age;

    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }
    @Override
    public String toString() {
        return "이름: " + name + ", 나이: " + age;
    }
    // 값이 같은지 비교하는 오버라이드
    @Override
    // Upcasting <--> Downcasting : ()obj로 강제 형 변환
    // 아래는 업케스팅
    public boolean equals(Object obj) {
        // this : 자기자신 , obj : 전달받은 객체
        if(this == obj) return true;
        if(obj == null || getClass() != obj.getClass()) return false;
        // 다운 케스팅
        Person other = (Person)obj;
        return this.name.equals(other.name) && this.age == other.age;
    }
}

public class Ex01_Main {
    public static void main(String[] args) {
        Person p1 = new Person("김사과",20);
        // System.out.println(p1.toString());
//        System.out.println(p1);
        // 16진수로 구성된 자바가 관리하는 메모리 속 주소 : @3b07d329
        Person p2 = new Person("반하나",25);
        Person p3 = new Person("김사과",20);
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        System.out.println(p1.equals(p2));
        System.out.println(p1.equals(p3));
        // 둘 다 false --> 메모리 주소가 다르기 때문에
        // 원래 equals는 주소가 같은지 확인하는 용이다.

        // obj 오버라이드 삽입 이후에는
        // 값 자체가 같은지 물어보기 때문에, p1.equals(p3)은 true이다.
    }
}
