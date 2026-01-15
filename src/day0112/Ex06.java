package day0112;

import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {
        /*
            문제
                첫줄에는 별 1개 둘째 줄에는 별 2개, N번째 줄에는 별 N개를 찍는 문제
                하지만, 오른쪽 기준으로 정렬한 별
            입력
                첫째 줄에 N(1 ≤ N ≤ 100)이 주어진다.
            출력
                첫째 줄부터 N번째 줄까지 차례대로 별을 출력한다.
         */
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();
        String empty = ""; // 왼쪽 정렬을 위한 공백의 수
        String star = "";

        for (int i = 0; i < T; i++) {
            // 공백 출력
            for (int j = 0; j < T - i - 1; j++) {
                System.out.print(" ");
            }
            star += "*";
            System.out.println(star);

            /*for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();*/
        }
    }
}
