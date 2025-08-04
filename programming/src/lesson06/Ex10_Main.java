package lesson06;

class ObjectBox {
    private Object item;

    // getSet method?
    public void set(Object item) {
        this.item = item;
    }

    public Object get() {
        return item;
    }

}
public class Ex10_Main {
    public static void main(String[] args) {
        ObjectBox box = new ObjectBox();

        box.set("사과");  // 문자열 저장
        // downcasting
        Object obj = box.get();
        // 강제 형변환
        String fruit = (String) obj;
        System.out.println("과일: "+fruit);

        box.set(123);
        obj = box.get();
        // String fruit = (String) obj; 잘못된 형변환 시 에러 발생

    }

}