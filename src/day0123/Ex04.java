package day0123;

import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {
        /*
            오답작성 10810번
            문제
                도현이는 바구니를 총 N개 가지고 있고, 각각의 바구니에는 1번부터 N번까지 번호가 매겨져 있다.
                또, 1번부터 N번까지 번호가 적혀있는 공을 매우 많이 가지고 있다. 가장 처음 바구니에는 공이 들어있지 않으며, 바구니에는 공을 1개만 넣을 수 있다.
                도현이는 앞으로 M번 공을 넣으려고 한다.
                도현이는 한 번 공을 넣을 때, 공을 넣을 바구니 범위를 정하고, 정한 바구니에 모두 같은 번호가 적혀있는 공을 넣는다.
                만약, 바구니에 공이 이미 있는 경우에는 들어있는 공을 빼고, 새로 공을 넣는다. 공을 넣을 바구니는 연속되어 있어야 한다.
            입력
                첫째 줄에 N (1 ≤ N ≤ 100)과 M (1 ≤ M ≤ 100)이 주어진다.
                둘째 줄부터 M개의 줄에 걸쳐서 공을 넣는 방법이 주어진다.
                각 방법은 세 정수 i j k로 이루어져 있으며, i번 바구니부터 j번 바구니까지에 k번 번호가 적혀져 있는 공을 넣는다는 뜻이다.
                예를 들어, 2 5 6은 2번 바구니부터 5번 바구니까지에 6번 공을 넣는다는 뜻이다. (1 ≤ i ≤ j ≤ N, 1 ≤ k ≤ N)
         */
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt(); // 바구니 개수
        int M = sc.nextInt(); // 공 넣는 횟수

        int[] basket = new int[N]; // 바구니 배열 (초기값 0)

        // M번 공 넣기
        for (int m = 0; m < M; m++) {
            int i = sc.nextInt(); // 시작 바구니
            int j = sc.nextInt(); // 끝 바구니
            int k = sc.nextInt(); // 넣을 공 번호

            // i번부터 j번까지 k로 덮어쓰기
            for (int idx = i - 1; idx <= j - 1; idx++) {
                basket[idx] = k;
            }
        }

        // 결과 출력
        for (int i = 0; i < N; i++) {
            System.out.print(basket[i] + " ");
        }
    }
}
