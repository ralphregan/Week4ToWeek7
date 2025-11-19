class Class4 {

    public static int fib(int n) {
        //I can simply modify it by using the return statement instead of result
        int result = 0;
        if (n < 2) {
            result = n;
            //return n;
        } else {
            result = fib(n - 1) + fib(n - 2);
           // return  fib(n - 1) + fib(n - 2);
        }
        // A methods always has a return statement  unless its void
        return result;
    }

    public static void main(String[] args) {
        fib(8);
        System.out.println(fib(15));
    }
}
