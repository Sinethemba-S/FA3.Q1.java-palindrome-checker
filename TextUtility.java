 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package palindromeapp;

/**
 *
 * @author STSambo
 */

/**
 * Parent class for text operations
 */
public class TextUtility {

    // Instance variable (non-static)
    protected String originalText;

    // Static variable to count checks
    public static int counter = 0;

    // Parameterized constructor
    public TextUtility(String text) {
        this.originalText = text;
    }

    // Default constructor
    public TextUtility() {
        this.originalText = "";
    }

    /**
     * Method to clean text:
     * - Remove spaces
     * - Convert to lowercase
     */
    public String cleanText() {
        return originalText.replaceAll("\\s+", "").toLowerCase();
    }
}        
