package lesson06;

public class Ex08_Main {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        sb.append("Hello");
        sb.append(" ");
        sb.append("World");
        sb.insert(6,"Java");
        sb.delete(0,6);
        sb.reverse();

        System.out.println(sb.toString());

        StringBuffer sb2 = new StringBuffer("Hello");
        sb2.append("Thread");
        sb2.insert(5,"Safe");
        sb2.reverse();

        System.out.println(sb2.toString());
    }
}
