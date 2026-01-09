package day0109;

import java.util.Scanner;
// 틀린 문제

public class Ex12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int result = 0;
        int max = 0;

        if (a > b && a > c) {
            max = a;
        } else if (b > a && b > c) {
            max = b;
        } else {
            max = c;
        }

        if (a == b && b == c) {
            result = 10000 + a * 1000;
        } else if (a == b) {
            result = 1000 + a * 100;
        } else if (a == c) {
            result = 1000 + a * 100;
        } else if (b == c) {
            result = 1000 + b * 100;
        } else {
            result = max * 100;
        }

        System.out.println(result);
    }
}
