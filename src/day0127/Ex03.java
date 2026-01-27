package day0127;

import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {
        // 문제: 9086번
        Scanner sc = new Scanner(System.in);

        int T = Integer.parseInt(sc.nextLine()); // 테스트 케이스
        for (int i = 0; i < T; i++) {
            String word = sc.nextLine(); // 단어 입력
            System.out.print(word.charAt(0));
            System.out.print(word.charAt(word.length() - 1));
            System.out.println();
        }
    }
}
