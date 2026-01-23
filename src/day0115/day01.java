package day0115;

import java.util.Scanner;

public class day01 {
    public static void main(String[] args) {
        /*
            총 N개의 정수가 주어졌을 때, 정수 v가 몇 개인지 구하는 프로그램을 작성하시오.
            첫째 줄에 정수의 개수 N(1 ≤ N ≤ 100)이 주어진다.
            둘째 줄에는 정수가 공백으로 구분되어져있다.
            셋째 줄에는 찾으려고 하는 정수 v가 주어진다.
            입력으로 주어지는 정수와 v는 -100보다 크거나 같으며, 100보다 작거나 같다.
        */
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(); // 정수의 개수
        int count = 0;

        int[] arr = new int[N]; // arr
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        int v = sc.nextInt(); // 찾을 정수 V
        for (int i = 0; i < N; i++) {
            if (arr[i] == v) {
                count++; // 카운트의 수를 올려서 이걸 값으로 나오게 함 (이부분을 못 만들음)
            }
        }
        System.out.println(count);
    }
}
