import java.util.Arrays;
public class PerfectShuffle {

        //---------------------------------------------------------------------------//

    public static int[] interleave(int[] a1, int[] a2) {
        int n = a1.length;
        int[] result = new int[2 * n];
        for (int i = 0; i < n; i++) {
            result[2 * i] = a1[i];
            result[2 * i + 1] = a2[i];
        }
        return result;
    }

        //---------------------------------------------------------------------------//
    public static int[] perfectShuffle(int[] a) {
        if (a.length % 2 != 0) {
            return a; // odd length → no shuffle
        }

        int mid = a.length / 2;
        int[] firstHalf = new int[mid];
        int[] secondHalf = new int[mid];

        // Copy halves
        for (int i = 0; i < mid; i++) {
            firstHalf[i] = a[i];
            secondHalf[i] = a[mid + i];
        }

        // Interleave them
        return interleave(firstHalf, secondHalf);
    }

        //---------------------------------------------------------------------------//


    public static int shuffleNumber(int n) {
        if (n <= 0 || n % 2 != 0) {
            return -1;
        }

        // start with original deck
        int[] deck = new int[n];
        for (int i = 0; i < n; i++) {
            deck[i] = i;
        }

        int[] shuffled = Arrays.copyOf(deck, n);
        int count = 0;

        do {
            shuffled = perfectShuffle(shuffled);
            count++;
        } while (!Arrays.equals(deck, shuffled));

        return count;
    }

    //---------------------------------------------------------------------------//
    public static void main(String[] args) {
        int[] a1 = {1, 2, 3};
        int[] a2 = {4, 5, 6};
        int n = 52;
        System.out.println("Interleave: " + Arrays.toString(interleave(a1, a2)));

        int[] deck = {1, 2, 3, 4};
        System.out.println("Perfect shuffle: " + Arrays.toString(perfectShuffle(deck)));

        System.out.println("Shuffle number : " + n + " is "+ shuffleNumber(n));
    }

    }


