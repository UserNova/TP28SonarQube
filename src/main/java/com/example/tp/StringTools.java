package com.example.tp;

public class StringTools {

    /**
     * Retourne un extrait sûr entre [start, end) avec gestion des bornes :
     * - start < 0  → 0
     * - end > length → length
     * - start >= end → ""
     * - s == null → IllegalArgumentException
     */
    public static String safeSlice(String s, int start, int end) {
        if (s == null) {
            throw new IllegalArgumentException("La chaîne ne doit pas être null");
        }

        int length = s.length();

        start = Math.max(0, start);
        end = Math.min(length, end);

        if (start >= end) {
            return "";
        }

        return s.substring(start, end);
    }

    /**
     * Retourne true si la chaîne est un palindrome
     * (en ignorant la casse et les espaces).
     */
    public static boolean isLoosePalindrome(String s) {
        if (s == null || s.isBlank()) {
            return false;
        }

        // Normalisation : suppression des espaces + casse uniforme
        String normalized = s.replaceAll("\\s+", "").toLowerCase();

        int left = 0;
        int right = normalized.length() - 1;

        while (left < right) {
            if (normalized.charAt(left) != normalized.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
