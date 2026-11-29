/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package palindromeapp;

/**
 *
 * @author STSambo
 */
import java.util.Scanner;

/**
 * Main class to run the application
 */
public class MainApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Create array of 5 words
        String[] words = {"level", "java", "madam", "hello", "racecar"};

        int palindromeCount = 0;

        // Count palindromes in array
        for (String word : words) {
            PalindromeChecker checker = new PalindromeChecker(word);

            if (checker.isPalindrome()) {
                palindromeCount++;
            }
        }

        // Display result
        System.out.println("Number of palindromes in array: " + palindromeCount);

        // Prompt user input
        System.out.print("Enter a word or sentence: ");
        String input = scanner.nextLine();

        // Create object
        PalindromeChecker checker = new PalindromeChecker(input);

        // Check palindrome
        if (checker.isPalindrome()) {
            System.out.println("It is a palindrome.");
        } else {
            System.out.println("Not a palindrome.");
        }

        // Show how many checks performed
        System.out.println("Total checks performed: " + TextUtility.counter);

        scanner.close();
    }
}
