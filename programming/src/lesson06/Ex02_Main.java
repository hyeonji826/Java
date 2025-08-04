package lesson06;

public class Ex02_Main {
    public static void main(String[] args) {
        try{
            int[] numbers ={1,2,3};
            System.out.println(numbers[3]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("배열 범위를 벗어났습니다."+e);
            System.out.println("배열 범위를 벗어났습니다."+e.getMessage());
        }
    }
}
