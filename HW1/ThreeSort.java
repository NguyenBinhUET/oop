public class ThreeSort {
    public static void main(String[] args) {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        int c = Integer.parseInt(args[2]);
        int first = Math.min(a, Math.min(b, c)), last = Math.max(a, Math.max(b, c)), second = a + b + c - first - last;
        System.out.print(first + " " + second + " " + last);
    }
}
