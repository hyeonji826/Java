package lesson04;

class Book {
    String title;

    public Book(String title) {
        this.title = title;
    }
    public void read(){
        System.out.println("책 \"" + title + "\"을 읽습니다.");
    }
}

public class Ex03_Main {
    /*
    public static void main(String[] args) {
        Object[] items = new Object[3];
        items[0] = "안녕하세요";
        items[1] = 100;
        items[2] = new Book("자바의 정석");


        // Object :최상위 부모 객체임.
        for(Object obj : items){
            if(obj instanceof String){
                System.out.println("문자열: "+obj);
            }else if(obj instanceof Integer){
                System.out.println("정수: "+obj);
            }else if(obj instanceof Book){
                Book book = (Book)obj;
                book.read();
            }
        }
    }
*/
    public class HeterogeneousArrayExample {
        public static void main(String[] args) {
            // Object 타입 배열로 이종 모음 구성
            Object[] items = new Object[3];

            items[0] = "안녕하세요";            // String
            items[1] = 100;                   // Integer (오토박싱)
            items[2] = new Book("자바의 정석"); // 사용자 정의 클래스

            // 배열 순회하며 타입 확인 및 처리
            for (Object obj : items) {
                if (obj instanceof String str) {
                    System.out.println("문자열: " + str);
                } else if (obj instanceof Integer num) {
                    System.out.println("정수: " + num);
                } else if (obj instanceof Book book) {
                    book.read();  // 자동으로 Book 타입으로 다운캐스팅됨
                }
            }
        }
    }
}