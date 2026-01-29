package day0128;

import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {
        // 문제: 2941
        Scanner sc = new Scanner(System.in);
        String[] croatia = {"c=", "c-", "dz=", "d-", "lj", "nj", "s=", "z="};
        String word = sc.next();
        for (String c : croatia) {
            word = word.replace(c, "*");
        }
        System.out.println(word.length());
    }
}
