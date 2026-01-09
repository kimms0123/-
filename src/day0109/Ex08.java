package day0109;

import java.util.Scanner;

public class Ex08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int year = sc.nextInt();

        if (year % 4 == 0) {
            if (year % 100 != 0) {
                System.out.println("1"); // 윤년
            } else {
                if (year % 400 == 0) {
                    System.out.println("1"); // 윤년
                } else {
                    System.out.println("0"); // 윤년이 아님
                }
            }
        } else {
            System.out.println("0");
        }
    }
}
