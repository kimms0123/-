package day0123;

import java.util.Scanner;

public class Ex07 {
    public static void main(String[] args) {
        // 문제 번호: 3052
        Scanner sc = new Scanner(System.in);

        boolean[] check = new boolean[42]; // 나머지 0~41
        int count = 0;

        for (int i = 0; i < 10; i++) {
            int A = sc.nextInt();
            int r = A % 42;

            if (!check[r]) {// 처음 나온 나머지라면
                check[r] = true; // ture로 체크
                count++;
            }
        }
        System.out.println(count);
    }
}
