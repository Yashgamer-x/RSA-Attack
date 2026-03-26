package org.yashgamer.rsa;

public class FactorizationAttack {

    /**
     * Factors n into p and q using naive trial division.
     * Assumes n is a product of two primes.
     *
     * @param n modulus
     * @return array {p, q} or null if factoring fails
     */
    public static long[] factor(long n) {
        for (long i = 2; i < n; i++) {
            if (n % i == 0) {
                return new long[]{i, n / i};
            }
        }
        return null;
    }

    /**
     * Executes the full factorization-based RSA attack.
     * Recovers p, q, computes d, and decrypts C.
     *
     * @param e public exponent
     * @param n modulus
     * @param C ciphertext
     */
    public static void execute(long e, long n, long C) {
        long[] factors = factor(n);

        if (factors == null) {
            System.out.println("Failed to factor n.");
            return;
        }

        long p = factors[0];
        long q = factors[1];

        long phi = (p - 1) * (q - 1);

        if (ModMath.gcd(e, phi) != 1) {
            System.out.println("Invalid RSA key: gcd(e, phi(n)) != 1");
            return;
        }

        long d = ModMath.modInverse(e, phi);

        if (d == -1) {
            System.out.println("Failed to compute modular inverse.");
            return;
        }

        long M = ModMath.modExp(C, d, n);

        System.out.println("p = " + p);
        System.out.println("q = " + q);
        System.out.println("d = " + d);
        System.out.println("M = " + M);
    }
}