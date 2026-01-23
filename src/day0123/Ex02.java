package day0123;

import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        /*
            문제
                N개의 정수가 주어진다. 이때 최솟값과 최대값을 구하는 프로그램 작성
            입력
                첫째 줄에 정수의 개수 N (1 ≤ N ≤ 1,000,000)이 주어진다.
                둘째 줄에는 N개의 정수를 공백으로 구분해서 주어진다.
                모든 정수는 -1,000,000보다 크거나 같고, 1,000,000보다 작거나 같은 정수이다.
         */
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt(); // N개의 정수
        int[] arr = new int[N]; // N개의 크기를 가진 배열 arr

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        int max = arr[0]; // 최대값
        int min = arr[0]; // 최소값

        for (int i = 0; i < N; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }

            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println(min);
        System.out.println(max);
    }
}
