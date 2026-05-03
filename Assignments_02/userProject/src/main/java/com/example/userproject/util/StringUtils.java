package com.example.userproject.util;

public final class StringUtils {

    private StringUtils() {
        // Private constructor to prevent instantiation
    }

    /**
     * Checks if a string is a palindrome, ignoring case and non-alphanumeric characters.
     * 
     * Test cases:
     * isPalindrome("A man, a plan, a canal: Panama") -> true
     * isPalindrome("race a car") -> false
     * isPalindrome(" ") -> true
     */
    public static boolean isPalindrome(String str) {
        if (str == null) {
            return false;
        }
        String cleaned = str.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        int left = 0;
        int right = cleaned.length() - 1;
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
