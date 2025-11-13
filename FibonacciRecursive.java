public class FibonacciRecursive {

    // Recursive function to calculate Fibonacci number
    public static int fibonacci(int n) {
        if (n <= 1)
            return n;      // Base case
        return fibonacci(n - 1) + fibonacci(n - 2);   // Recursive call
    }

    public static void main(String[] args) {
        int n = 10;  // Example
        System.out.println("Fibonacci number at position " + n + " is: " + fibonacci(n));
    }
}
