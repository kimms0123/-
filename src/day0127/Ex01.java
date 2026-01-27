package day0127;

import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        // 문제: 27866번
        Scanner sc = new Scanner(System.in);

        String S = sc.nextLine(); // 소문자와 대문자로 이루어지는 단어
        int i = sc.nextInt(); // 정수

        System.out.println(S.charAt(i - 1)); // charAt: String에서 특정 위치의 글자 하나를 꺼내오는 함수
    }
}
