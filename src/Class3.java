
    class Class3 {

        public static int f(int n) {
            // THe error is the void in the method.
            // I chose Int over the void because there is a return statement
            if (n < 2) {
                return n;
            } else {
                // Recursive case: f(n) = f(n-1) + f(n-2)
                return f(n-1) + f(n-2);
            }
        }

        public static void main(String[] args) {
            System.out.println( f( 28));
        }
    }
