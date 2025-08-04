package lesson06;

public class Ex01_Main {
    public static void main(String[] args) {
        try{
            int result = 10/0;
            System.out.println("결과: " + result);
        }catch(ArithmeticException e){
            // e 는 객체
            System.out.println("예외 발생: " + e.getMessage());
        }finally{
            System.out.println("이 코드는 항상 실행됩니다.");
        }
    }
}
