import java.util.Arrays;

public class PrimeTwins {
    public static int[][] primeTwins(int amount) {

        int[][] result = new int[amount][2];
        int count = 0;
        int num = 2;

        while (count < amount) {
            if (isPrime(num) && isPrime(num + 2)) {
                result[count][0] = num;
                result[count][1] = num + 2;
                count++;
            }
            num++;
        }

        return result;
    }

    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        int amount = 10;
        int[][] twins = primeTwins(amount);

        for (int i = 0; i < twins.length; i++) {
            System.out.println(Arrays.toString(twins[i]));
        }
    }
}
/*For the second question (What would have to be changed if, instead of the
first amount prime twins, only amount random prime twins were to be returned?)
You can’t pick random ones until you know what’s available.
So instead of stopping after finding amount pairs, collect all twin primes
up to some large limit(say 10,000 or 100,000 — depending on how many you want).*/