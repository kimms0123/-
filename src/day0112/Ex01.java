package day0112;

import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int repeat = N / 4;
        String result = "";

        for (int i = 0; i < repeat; i++) {
            result += "long ";
        }
        System.out.println(result + "int");
        sc.close();
    }
}
