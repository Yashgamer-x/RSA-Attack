package org.yashgamer.rsa;

public class ModMath {

    /**
     * Computes (base^exp) mod using repeated multiplication.
     * This is a naive implementation (O(exp)).
     *
     * @param base the base value
     * @param exp  the exponent
     * @param mod  the modulus
     * @return (base^exp) % mod
     */
    public static long modExp(long base, long exp, long mod) {
        long result = 1;

        for (long i = 0; i < exp; i++) {
            result = (result * base) % mod;
        }

        return result;
    }

    /**
     * Computes the greatest common divisor (GCD) of two numbers.
     *
     * @param a first number
     * @param b second number
     * @return gcd(a, b)
     */
    public static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    /**
     * Finds the modular inverse of e modulo phi using brute force.
     * That is, finds d such that:
     *      (d * e) % phi == 1 <br>
     *
     * Returns -1 if no such value exists (i.e., gcd(e, phi) != 1).
     *
     * @param e   public exponent
     * @param phi Euler's totient function value
     * @return modular inverse d, or -1 if it does not exist
     */
    public static long modInverse(long e, long phi) {
        for (long d = 1; d < phi; d++) {
            if ((d * e) % phi == 1) {
                return d;
            }
        }
        return -1; // no inverse exists
    }
}