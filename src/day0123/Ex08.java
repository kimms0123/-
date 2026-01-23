package day0123;

import java.util.Scanner;

public class Ex08 {
    public static void main(String[] args) {
        // 문제 번호: 10811
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int M = sc.nextInt();
        int[] basket = new int[N];

        // 바구니 번호
        for (int i = 0; i < N; i++) {
            basket[i] = i + 1;
        }

        for (int m = 0; m < M; m++) {
            int i = sc.nextInt() - 1; // 인덱스 맞추기
            int j = sc.nextInt() - 1;

            // 구간 뒤집기
            while (i < j) {
                int temp = basket[i];
                basket[i] = basket[j];
                basket[j] = temp;

                i++;
                j--;
            }
        }

        // 3. 출력
        for (int i = 0; i < N; i++) {
            System.out.print(basket[i] + " ");
        }
    }
}
