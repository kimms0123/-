package day0127;

import java.util.Scanner;

public class Ex08 {
    public static void main(String[] args) {
        // 문제: 1152번
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine().trim();

        if (str.isEmpty()) {
            System.out.println(0);
        } else {
            String[] resultStr = str.split("\\s+");
            System.out.println(resultStr.length);
        }
    }
}
