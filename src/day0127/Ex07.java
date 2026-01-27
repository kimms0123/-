package day0127;

import java.util.Scanner;

public class Ex07 {
    public static void main(String[] args) {
        // 문제: 2675번
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt(); // 테스트 케이스

        // 테스트 케이스만큼 문자 입력
        for (int i = 0; i < T; i++) {
            int R = sc.nextInt(); // 반복 횟수
            String S = sc.next(); // 문자열

            // 글자 길이만큼 반복문 돌림
            for (int j = 0; j < S.length(); j++) {
                // 글자 반복
                for (int k = 0; k < R; k++) {
                    System.out.print(S.charAt(j));
                }
            }
            System.out.println();
        }
    }
}
