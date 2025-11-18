package lab12.ITP_labs;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String a = s.nextLine().toLowerCase();
        int cnt = 0;
        for (int i = 0; i < a.length(); i++) {
            char c = a.charAt(i);
            if ((c == 'a') | (c == 'e') | (c == 'i') | (c == 'o') | (c == 'u')) {
                cnt += 1;
            }
        }
        System.out.print("The count of vowels is " + cnt);
    }
}
