    package b033.RecurcisveFunction.templates;


    /**************************************
     Part 1) Interpretation of the function f(x, y):

     Given:
     if y = 0 then x
     else f(x-1, y-1)
     fi

     Examples:
     f(5, 0) = 5
     f(5, 1) = f(4, 0) = 4
     f(5, 2) = f(4, 1) = f(3, 0) = 3
     → In general: f(x, y) = x - y (for y ≥ 0)

     Non-termination:
     For negative values of y (y < 0), y becomes smaller in every recursive call,
     so the stopping condition y = 0 is never reached.

     Extension:
     To make the algorithm terminate for all integer values of y,
     we must always move y toward 0:
     - If y > 0: call f(x - 1, y - 1)
     - If y < 0: call f(x + 1, y + 1)

     ***********************************************/
    public class RecursiveFunction {

        // Recursive version
        public static int rec(int x, int y) {
            if (y == 0) {
                return x;
            } else if (y > 0) {
                return rec(x - 1, y - 1);
            } else { // y < 0
                return rec(x + 1, y + 1);
            }
        }

        // Iterative version
        public static int iter(int x, int y) {
            while (y != 0) {
                if (y > 0) {
                    x--;
                    y--;
                } else { // y < 0
                    x++;
                    y++;
                }
            }
            return x;
        }

        public static void main(String[] args) {
            // Test cases for both methods
            System.out.println("rec(5, 2)  = " + rec(5, 2));   // Expected: 3
            System.out.println("rec(5, -2) = " + rec(5, -2));  // Expected: 7
            System.out.println("rec(5, 0)  = " + rec(5, 0));   // Expected: 5

            System.out.println("iter(5, 2)  = " + iter(5, 2));  // Expected: 3
            System.out.println("iter(5, -2) = " + iter(5, -2)); // Expected: 7
            System.out.println("iter(5, 0)  = " + iter(5, 0));  // Expected: 5
        }
    }

