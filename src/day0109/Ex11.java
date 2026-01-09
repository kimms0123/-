package day0109;

import java.util.Scanner;
// 틀린문제

public class Ex11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int Htime = sc.nextInt();
        int Mtime = sc.nextInt();
        int cookTime = sc.nextInt();

        Mtime += cookTime;
        if (Mtime >= 60) {
            Htime += Mtime / 60;
            Mtime = Mtime % 60;
        }
        if (Htime >= 24) {
            Htime = Htime % 24;
        }

        System.out.println(Htime + " " + Mtime);
        sc.close();
    }
}
