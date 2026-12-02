package leetcode;

// Given two strings s and t, return true if t is an anagram of s, and false otherwise.
// An anagram is a word formed by rearranging the letters of another word,
// using all the original letters exactly once.
// Constraints: 1 <= s.length, t.length <= 5 * 10^4; s and t consist of lowercase English letters.

import java.util.HashMap;
import java.util.Map;

public class ValidAnagram {

    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        Map<Character, Integer> countS = new HashMap<>();
        Map<Character, Integer> countT = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int current = countS.getOrDefault(c, 0);
            countS.put(c, current + 1);
        }

        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            int current = countT.getOrDefault(c, 0);
            countT.put(c, current + 1);
        }

        return countS.equals(countT);
    }

    public static void main(String[] args) {
        ValidAnagram solution = new ValidAnagram();

        // Test 01
        boolean result01 = solution.isAnagram("anagram", "nagaram");
        System.out.println(result01);

        // Test 02
        boolean result02 = solution.isAnagram("rat", "car");
        System.out.println(result02);

        // Test 03
        boolean result03 = solution.isAnagram("ab", "abb");
        System.out.println(result03);
    }
}
