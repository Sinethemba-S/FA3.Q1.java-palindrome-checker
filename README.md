# Java Palindrome Checker Application
### Tech Stack: Java SE (NetBeans IDE)

## Project Overview
An Object-Oriented palindrome verification utility built during my 1st year in Systems Development at Boston City Campus. The application cleans, reverses, and validates both single words and full sentences while tracking execution metrics across instances.

## Key Features
* **Text Sanitization:** Strips whitespace and normalizes casing via a dedicated `cleanText()` parent method.
* **Batch & Interactive Checking:** Evaluates predefined word arrays alongside live user console input.
* **Execution Tracking:** Uses a `static` counter variable and static initialization block to monitor class loading and total checks performed.

## Java Concepts Demonstrated
* **Inheritance & `super`:** Organized under `palindromeapp` with `PalindromeChecker` extending `TextUtility` and invoking `super(text)`.
* **String Memory & Mutability:** Contrasts `String`, `StringBuffer`, and `StringBuilder` reversal mechanics (mutability, memory usage, and the String Constant Pool).
* **Enumerations:** Uses a custom `TextType` enum (`WORD`, `SENTENCE`, `UNKNOWN`) for input classification.
