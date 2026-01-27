package day0127;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ex11 {
    public static void main(String[] args) throws IOException { // 오류 방지를 위해 입출력 예외처리 필수
        // 문제: 11718번
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line;

        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
    }
}
