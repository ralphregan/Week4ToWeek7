public class Class2 {

    public static void print(int a, int b, int c) {
        if (a > b) {
            System.out.println("a is larger than b.");
        }
        if (a > c) {
            System.out.println("a is larger than c.");
        }
        if (b > a && b > c) {
            System.out.println("b is larger than a.");
            System.out.println("b is larger than c.");
        }
        if (c > a) {
            System.out.println("c is larger than a.");
        }
        if (c > b) {
            System.out.println("c is larger than b.");
        }
    }

    public static void main(String[] args) {
        print(1, 2, 3);
    }
}
