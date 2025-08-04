package lesson06;

class Box<T>{
    private T item;
    public void set(T item){
        this.item = item;
    }
    public T get(){
        return item;
    }
}

public class Ex11_Main {
    public static void main(String[] args) {
        // 앞에만 잘 맞춰주면 뒤에는 생략가능함
        Box<String> stringBox = new Box<>();
        stringBox.set("바나나");
        String fruit = stringBox.get(); // 형변환 없이 꺼냄
        System.out.println("과일 : " + fruit);

        Box<Integer> intBox = new Box<>();
        intBox.set(100);
        // 자동 언박싱
        int number = intBox.get(); // 형변환 없이 꺼냄
        System.out.println("숫자 : " + number);
    }
}
