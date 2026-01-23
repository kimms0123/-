package day0123;

import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {
        // 문제 번호 5597
        Scanner sc = new Scanner(System.in);

        boolean[] arr = new boolean[31];
        // 제출한 학생
        for (int i = 0; i < 28; i++) {
            int n = sc.nextInt();
            arr[n] = true;
        }

        // 제출 안 한 학생
        for (int i = 1; i <= 30; i++) {
            if (!arr[i]) {
                System.out.println(i);
            }
        }
    }
}
