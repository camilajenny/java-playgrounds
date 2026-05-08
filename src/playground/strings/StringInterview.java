package playground.strings;

import java.io.StringWriter;
import java.util.HashSet;

public class StringInterview {
    public static void main(String[] args) {
//        System.out.println(lengthEncoding("aaaabbbcccd"));
        System.out.println(nonRepeating("swiss"));
    }

    private static char nonRepeating(String s) {
        int[] alphabet = new int["abcdefghijklmnopqrstuvwxyz".length()];
        for (char c : s.toCharArray()) {
            alphabet[c - 'a']++;
        }
        for (char c : s.toCharArray()) {
            if (alphabet[c - 'a'] == 1)
                return c;
        }
        throw new IllegalArgumentException("every character duplicated");
    }

    private static String lengthEncoding(String s) {
        char cur = s.charAt(0);
        int l = 1;
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        for (int i = 1; i < n; i++) {
            if (s.charAt(i) == cur) {
                l++;
            } else {
                sb.append(cur);
                sb.append(l);
                cur = s.charAt(i);
                l = 1;
            }
        }
        sb.append(cur);
        sb.append(l);
        return sb.toString();
    }
}
