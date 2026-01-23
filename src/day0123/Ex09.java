package day0123;

import java.util.Scanner;

public class Ex09 {
    public static void main(String[] args) {
        // 문제: 1546
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt(); // 시험본 과목의 개수
        int[] score = new int[N];

        // 점수 입력
        for (int i = 0; i < N; i++) {
            score[i] = sc.nextInt();
        }

        int M = score[0];
        // 최대값
        for (int i = 1; i < N; i++) {
            if (score[i] > M) {
                M = score[i];
            }
        }
        // 점수 조작
        double sum = 0;
        for (int i = 0; i < N; i++) {
            sum += (double) score[i] / M * 100;
        }

        // 평균
        System.out.println(sum / N);

    }
}
