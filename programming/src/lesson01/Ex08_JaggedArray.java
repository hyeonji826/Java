package lesson01;

public class Ex08_JaggedArray {
    public static void main(String[] args) {
        // 1차원은 배열의 크기를 무조건 정해줘야 하고,
        // 2차원은 가변배열이 가능하기 때문에, 열의 크기를 정해주지 않아도 된다. 단, 행의 크기는 정해야 한다.
        int[][] jagged = new int[3][];

        // 가변 배열
        jagged[0] = new int[] { 1, 2 };
        jagged[1] = new int[] { 3, 4, 5 };
        jagged[2] = new int[] { 6 };

        System.out.println("jagged[0][0] = " + jagged[0][0]);
        System.out.println("jagged[0][1] = " + jagged[0][1]);

        System.out.println("jagged[1][0] = " + jagged[1][0]);
        System.out.println("jagged[1][1] = " + jagged[1][1]);
        System.out.println("jagged[1][2] = " + jagged[1][2]);

        System.out.println("jagged[2][0] = " + jagged[2][0]);
    }
}
