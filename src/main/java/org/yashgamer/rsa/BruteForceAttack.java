package org.yashgamer.rsa;

public class BruteForceAttack {

    /**
     * Attempts to recover the plaintext M by trying all values from 0 to n-1.
     * Uses naive modular exponentiation for each candidate.
     *
     * @param e public exponent
     * @param n modulus
     * @param C ciphertext
     * @return recovered plaintext M, or -1 if no match is found
     */
    public static long recoverMessage(long e, long n, long C) {
        for (long M = 0; M < n; M++) {
            if (ModMath.modExp(M, e, n) == C) {
                return M;
            }
        }
        return -1;
    }
}