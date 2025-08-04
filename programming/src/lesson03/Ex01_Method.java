package lesson03;

public class Ex01_Method {
    //1. 반환값이 없고 매개변수도 없는 메서드
    public void printHello(){
        // 메서드는 객체 생성 함수
        System.out.println("안녕하세요!");
    }
    //2. 반환값이 없고 매개변수가 있는 메서드
    public  void printName(String name){
        System.out.println("이름:"+ name);
    }
    //3. 반환값이 있고 매개변수가 없는 메서드
    public int getRandomNumber(){
        return (int)(Math.random()*100);
    }
    //4. 반환값이 있고 매개변수가 있는 메서드
    public int multiply(int a, int b){
        return a*b;
    }
    //5. 가변 매개변수를 사용한 메서드
    public int sumAll(int... numbers){
        // 초기화
        int sum = 0;
        for(int n : numbers){
            sum += n;
        }
        return sum;
    }

    // 자기 클래스로 객체 생성(시작점)
    // static은 알아서 메모리에 올라감.
    public static void main(String[] args) {
       Ex01_Method ex01_Method = new Ex01_Method();
       ex01_Method.printHello();
       ex01_Method.printName("김사과");

       // return 형이 있기때문에 변수안에 값을 담아야한다.
        int rand = ex01_Method.getRandomNumber();
        System.out.println("랜덤 숫자:"+rand);

        int result = ex01_Method.multiply(4,5);
        System.out.println("4*5 = "+result);

        int total = ex01_Method.sumAll(1,2,3,4,5);
        System.out.println("1부터 5까지의 합:"+total);
        System.out.println("합(매개변수 X):"+ex01_Method.sumAll());
    }

}

