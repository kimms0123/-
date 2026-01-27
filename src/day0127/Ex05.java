package day0127;

import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {
        // 문제: 11720
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        String n = sc.next();

        int sum = 0;
        for (int i = 0; i < N; i++) {
            sum += n.charAt(i) - '0';
        }
        System.out.println(sum);
    }
}
