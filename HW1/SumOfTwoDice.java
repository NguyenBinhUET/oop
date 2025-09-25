import java.util.Random;
public class SumOfTwoDice {
    public static void main(String[] args) {
        Random rand = new Random();
        int a = rand.nextInt(6) + 1, b = rand.nextInt(6) + 1;
        System.out.print(a + b);
    }
}
