package day0109;

import java.util.Scanner;

public class Ex16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long X = sc.nextLong();
        int N = sc.nextInt();
        int result = 0;

        for (int i = 1; i <= N; i++) {
            int a = sc.nextInt(); // 가격
            int b = sc.nextInt(); // 금액
            result += a * b;
        }
        if (result == X) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}
