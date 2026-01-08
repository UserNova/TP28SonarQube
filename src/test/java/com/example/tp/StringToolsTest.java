package com.example.tp;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests de la classe StringTools")
class StringToolsTest {

    private StringTools tools;

    @BeforeEach
    void setUp() {
        tools = new StringTools();
    }

    // =========================
    // Tests de safeSlice
    // =========================

    @Nested
    @DisplayName("Méthode safeSlice")
    class SafeSliceTests {

        @Test
        @DisplayName("Doit lever une exception si la chaîne est null")
        void safeSlice_null_throwsException() {
            assertThrows(
                IllegalArgumentException.class,
                () -> tools.safeSlice(null, 0, 1)
            );
        }

        @Test
        @DisplayName("Gestion correcte des bornes")
        void safeSlice_boundsHandledCorrectly() {
            assertAll(
                () -> assertEquals("", tools.safeSlice("abc", 2, 2)),
                () -> assertEquals("bc", tools.safeSlice("abc", 1, 5)),   // end > length
                () -> assertEquals("ab", tools.safeSlice("abc", -10, 2)), // start < 0
                () -> assertEquals("", tools.safeSlice("abc", 3, 0))     // start >= end
            );
        }
    }

    // =========================
    // Tests de isLoosePalindrome
    // =========================

    @Nested
    @DisplayName("Méthode isLoosePalindrome")
    class PalindromeTests {

        @Test
        @DisplayName("Palindromes valides (casse et espaces ignorés)")
        void validPalindromes() {
            assertTrue(tools.isLoosePalindrome("Kayak"));
            assertTrue(tools.isLoosePalindrome("n u r s e s r u n"));
        }

        @Test
        @DisplayName("Chaînes non palindromes")
        void invalidPalindromes() {
            assertFalse(tools.isLoosePalindrome("abc"));
            assertFalse(tools.isLoosePalindrome(null));
        }
    }
}
