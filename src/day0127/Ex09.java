package day0127;

import java.util.Scanner;

public class Ex09 {
    public static void main(String[] args) {
        // 문제: 2908번
        Scanner sc = new Scanner(System.in);

        String A = sc.next();
        String newA = "";
        String B = sc.next();
        String newB = "";

        for (int i = A.length() - 1; i >= 0; i--) {
            newA += A.charAt(i);
        }
        for (int i = B.length() - 1; i >= 0; i--) {
            newB += B.charAt(i);
        }
        if (Integer.parseInt(newA) > Integer.parseInt(newB)) {
            System.out.println(newA);
        } else {
            System.out.println(newB);
        }
    }
}
