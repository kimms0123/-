package day0128;

import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        // 문제 3003번
        Scanner sc = new Scanner(System.in);

        int[] correct = {1, 1, 2, 2, 2, 8}; // 맞는 체스의 개수
        int[] input = new int[6]; // 입력하는 체스의 개수

        // 체스 개수 입력
        for (int i = 0; i < 6; i++) {
            input[i] = sc.nextInt();
        }

        // 결과
        for (int i = 0; i < 6; i++) {
            System.out.print(correct[i] - input[i] + " ");
        }
    }
}
