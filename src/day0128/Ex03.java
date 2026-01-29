package day0128;

import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {
        // 문제: 2444
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        for (int i = 0; i < N; i++) {
            // 공백
            for (int j = 0; j < N - 1 - i; j++) {
                System.out.print(" ");
            }
            // 별
            for (int j = 0; j < 2 * i + 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = N - 2; i >= 0; i--) {
            // 공백
            for (int j = 0; j < N - 1 - i; j++) {
                System.out.print(" ");
            }
            // 별
            for (int j = 0; j < 2 * i + 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
