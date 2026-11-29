package palindromeapp;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author STSambo
 */

/**
 * Child class that checks for palindrome
 */
public class PalindromeChecker extends TextUtility {

    // Static block
    static {
        System.out.println("Palindrome Checker Loaded.");
    }

    // Constructor using super
    public PalindromeChecker(String text) {
        super(text);
    }

    /**
     * Method to check if text is a palindrome
     */
    public boolean isPalindrome() {

        // Clean text from parent class
        String cleaned = cleanText();

        // Using StringBuilder to reverse text
        StringBuilder sb = new StringBuilder(cleaned);
        String reversed = sb.reverse().toString();

        // Increment counter
        counter++;

        // Compare original and reversed
        return cleaned.equals(reversed);
    }
}
