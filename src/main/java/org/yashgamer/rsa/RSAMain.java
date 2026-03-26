package org.yashgamer.rsa;

import java.util.Scanner;

public class RSAMain {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter e: ");
        long e = scanner.nextLong();

        System.out.print("Enter n: ");
        long n = scanner.nextLong();

        System.out.print("Enter C: ");
        long C = scanner.nextLong();

        System.out.println("\n========== RESULTS ==========");

        // Attack 1
        TimerUtil timer1 = new TimerUtil();
        timer1.start();
        long M1 = BruteForceAttack.recoverMessage(e, n, C);
        timer1.stop();

        System.out.println("\nAttack 1 (Brute Force)");
        System.out.println("M = " + M1);
        System.out.println("Time = " + timer1);

        // Attack 2
        TimerUtil timer2 = new TimerUtil();
        timer2.start();
        System.out.println("\nAttack 2 (Factorization)");
        FactorizationAttack.execute(e, n, C);
        timer2.stop();

        System.out.println("Time = " + timer2);

        scanner.close();
    }
}
