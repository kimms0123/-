package day0128;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ex04 {
    public static void main(String[] args) throws IOException {
        // 문제: 10988번
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String word = br.readLine(); // 예외 처리

        // 문자열 역순
        StringBuffer sb = new StringBuffer(word);
        String reverse = sb.reverse().toString();

        if (word.equals(reverse)) {
            System.out.println(1);
        } else {
            System.out.println(0);
        }


    }
}
