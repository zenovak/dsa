package com.zenovak.dynamic;

public class Fibonacci {

    public static void main(String[] args) {
        var n = 10; // f(3) = 2
        System.out.println(tailRecursiveSolve(n));
        System.out.println(recursive(n));
    }

    /**
     * Given Fibonacci is f(n) = f(n-1) + f(n-2)
     * @param n sequence number
     * @return solution n
     */
    private static int recursive(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;

        return recursive(n - 1) + recursive(n-2);
    }

    private static int tailRecursiveSolve(int numOfN) {
        return tailRecursiveSolve(1, 0, numOfN, 2);
    }
    private static int tailRecursiveSolve(int n1, int n2, int targetN, int currentN) {
        if (targetN == 0) return 0;
        if (targetN == 1) return 1;
        if (targetN == currentN) return n1 + n2;
        currentN++;

        return tailRecursiveSolve(n1 + n2, n1, targetN, currentN);
    }
}
