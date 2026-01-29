package day0128;

import java.util.Scanner;

public class Ex07 {
    public static void main(String[] args) {
        // 문제 1316번
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (checkGroupWord(sc.next())) {
                count++;
            }
        }

        System.out.println(count);
        sc.close();
    }

    public static boolean checkGroupWord(String str) {
        // 알파벳 사용 여부를 체크할 배열 (a-z)
        boolean[] checked = new boolean[26];
        int prev = 0; // 이전 문자 저장용

        for (int i = 0; i < str.length(); i++) {
            int now = str.charAt(i); // 현재 문자의 ASCII 값

            // 1. 이전 문자와 현재 문자가 다른 경우
            if (prev != now) {
                // 해당 문자가 이미 등장한 적이 있다면 그룹 단어가 아님
                if (checked[now - 'a']) {
                    return false;
                } else {
                    // 처음 등장한 문자라면 true로 변경하고 기록
                    checked[now - 'a'] = true;
                    prev = now;
                }
            }
            // 2. 이전 문자와 현재 문자가 같다면 연속된 것이므로 계속 진행
        }
        return true;
    }
}
