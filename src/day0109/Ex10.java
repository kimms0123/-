package day0109;

import java.util.Scanner;
// 다시 풀어볼 문제

public class Ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int H = sc.nextInt();
        int M = sc.nextInt();

        if (M >= 45) {
            M -= 45;
        }else {
            M = 60 - (45 - M);
            H--;
            if (H < 0) {
                H = 23;
            }
        }
        System.out.println(H + " "+M);
        sc.close();
    }
}
