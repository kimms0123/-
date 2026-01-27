package day0127;

import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {
        // 문제: 10809번
        Scanner sc = new Scanner(System.in);

        String S = sc.nextLine();

        for (char c = 'a'; c <= 'z'; c++) {
            System.out.print(S.indexOf(c) + " ");
        }
    }
}
