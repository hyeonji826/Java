package lesson07;

import java.util.TreeSet;

class Student implements Comparable<Student> {
    String name;
    int score;

    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    // 오름차순시 꼭 구현해야하는것
    @Override
    public int compareTo(Student o) {
        /*
            a < b : -1
            a == b : 0
            a > b : 1
        */
        // 만약 내림차순으로 바꾸고 싶다면 아래와 같이 매개변수 위치를 바꿔주면 된다.
        return Integer.compare(o.score,this.score);
        // 오름차순
        // return Integer.compare(this.score, o.score);
    }

    @Override
    public String toString() {
        return name+" ("+score+"점)";
    }
}

//

public class Ex03_Main {
    public static void main(String[] args) {
        TreeSet<Student> set = new TreeSet<>();
        set.add(new Student("김사과", 90));
        set.add(new Student("반하나", 85));
        set.add(new Student("오렌지", 95));
        set.add(new Student("이메론", 92));
        set.add(new Student("배애리", 85));    // 중복점수가 되면 제거됨


        for (Student s : set) {
            System.out.println("-"+s);}
    }
}
