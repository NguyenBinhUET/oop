public class Distance {
    public static void main(String[] args) {
        int x = Integer.parseInt(args[0]), y = Integer.parseInt(args[1]);
        double distance = Math.sqrt(x * x + y * y);
        System.out.print(distance);
    }
}
