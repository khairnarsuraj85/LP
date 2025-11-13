public class FibonacciIterative {

    // Function to calculate Fibonacci number without recursion
    public static int fibonacci(int n) {
        if (n <= 1)
            return n;

        int a = 0, b = 1, c = 0;

        for (int i = 2; i <= n; i++) {
            c = a + b;  // Current Fibonacci number
            a = b;      // Move forward
            b = c;
        }

        return c;
    }

    public static void main(String[] args) {
        int n = 10;  // Example
        System.out.println("Fibonacci number at position " + n + " is: " + fibonacci(n));
    }
}
