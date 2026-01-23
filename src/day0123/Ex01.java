package day0123;

import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        /*
            문제
                정수 N개로 이루어진 수열 A와 X가 주어진다. 이때 A에서 X보다 작은 수를 모두 출력하는 프로그램
            입력
                첫째 줄에 N과 X가 주어진다. (1 ≤ N, X ≤ 10,000)
                둘째 줄에 수열 A를 이루는 정수 N개가 주어진다.
                주어지는 정수는 모두 1보다 크거나 같고, 10,000보다 작거나 같은 정수이다.
         */

        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int X = sc.nextInt();
        int[] A = new int[N]; // 10개의 공백을 지닌 배열 A

        for (int i = 0; i < N; i++) {
            // N만큼 돌림
            A[i] = sc.nextInt(); // i번째에 수 입력
        }
        for (int i = 0; i < N; i++) {
            if (A[i] < X) {
                System.out.println(A[i]);
            }
        }
    }
}
