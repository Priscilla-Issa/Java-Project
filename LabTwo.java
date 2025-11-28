package griffith;

import java.util.Scanner;
import java.util.Arrays;

public class LabTwo {
    // Name: Adebayo Ezekiel Faith
    // Student Number: 323212
    // Module: Computer Programming
    // Assignment number: 2

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ===== MAIN MENU LOOP =====
        while (true) {
            // Print menu options
            System.out.println("\n===== MENU =====");
            System.out.println("1. Caesar Cipher");
            System.out.println("2. Triangle Pattern");
            System.out.println("3. Anagram Check");
            System.out.println("4. Exit");

            // Ask user for menu choice
            System.out.print("Enter your choice: ");
            while (!input.hasNextInt()) {
                System.out.println("That's not a number! Try again:");
                input.next();
            }
            int choice = input.nextInt();

            // Validate menu choice
            if (choice < 1 || choice > 4) {
                System.out.println("Invalid choice! Enter 1-4.");
                continue; // show menu again
            }

            // ===== TASK ONE: CAESAR CIPHER =====
            if (choice == 1) {
                while (true) {
                    // Ask for shift amount
                    System.out.print("Enter a shift amount: ");
                    while (!input.hasNextInt()) {
                        System.out.println("That's not a number! Try again:");
                        input.next();
                    }
                    int shift = input.nextInt();

                    input.nextLine(); // clear buffer
                    // Ask for word or phrase
                    System.out.print("Enter the word/phrase to encode: ");
                    String text = input.nextLine();

                    // Encode using Caesar Cipher
                    String encoded = caesarCipher(text, shift);
                    System.out.println("Encoded word/phrase: " + encoded);

                    // Ask if user wants to repeat task
                    System.out.println("\n1. Encode another\n2. Return to menu");
                    int repeat = input.nextInt();
                    input.nextLine();
                    if (repeat == 2) break;
                }

                // ===== TASK TWO: TRIANGLE PATTERN =====
            } else if (choice == 2) {
                while (true) {
                    System.out.print("Enter pattern: ");
                    String pattern = input.next();

                    // Ask for start number
                    System.out.print("Enter start number: ");
                    while (!input.hasNextInt()) {
                        System.out.println("That's not a number! Try again:");
                        input.next();
                    }
                    int start = input.nextInt();

                    // Ask for end number
                    System.out.print("Enter end number: ");
                    while (!input.hasNextInt()) {
                        System.out.println("That's not a number! Try again:");
                        input.next();
                    }
                    int end = input.nextInt();

                    // Validate start ≤ end
                    if (end < start) {
                        System.out.println("End number must be >= start. Try again.");
                        continue;
                    }

                    // Print triangle pattern
                    printTriangle(pattern, start, end);

                    // Ask if user wants to repeat task
                    System.out.println("\n1. Print another triangle\n2. Return to menu");
                    int repeat = input.nextInt();
                    if (repeat == 2) break;

                }

                // ===== TASK THREE: ANAGRAM CHECK =====
            } else if (choice == 3) {
                input.nextLine(); // clear buffer
                while (true) {
                    // Ask for first word/phrase
                    System.out.print("Enter first word/phrase: ");
                    String first = input.nextLine();

                    // Ask for second word/phrase
                    System.out.print("Enter second word/phrase: ");
                    String second = input.nextLine();

                    // Check if they are anagrams
                    if (checkAnagram(first, second)) {
                        System.out.println("They are anagrams!");
                    } else {
                        System.out.println("They are NOT anagrams.");
                    }

                    // Ask if user wants to repeat task
                    System.out.println("\n1. Check another\n2. Return to menu");
                    int repeat = input.nextInt();
                    input.nextLine();
                    if (repeat == 2) break;
                }

                // ===== EXIT =====
            } else if (choice == 4) {
                System.out.println("Exiting program. Goodbye!");
                break;
            }
        }
    }

    // ===== METHOD: CAESAR CIPHER =====
    // Encodes a string with the given shift
    private static String caesarCipher(String text, int shift) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            // Check lowercase letters
            if (c >= 'a' && c <= 'z') {
                c = (char)((c - 'a' + shift) % 26 + 'a');
            }
            // Check uppercase letters
            else if (c >= 'A' && c <= 'Z') {
                c = (char)((c - 'A' + shift) % 26 + 'A');
            }
            // Keep spaces and punctuation unchanged
            result += c;
        }
        return result;
    }

    // ===== METHOD: TRIANGLE PATTERN =====
    // Prints triangle of given pattern from start to end
    private static void printTriangle(String pattern, int start, int end) {
        for (int i = start; i <= end; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(pattern);
            }
            System.out.println();
        }
    }

    // ===== METHOD: ANAGRAM CHECK =====
    // Returns true if two words/phrases are anagrams
    private static boolean checkAnagram(String first, String second) {
        // Remove spaces and convert to lowercase
        String str1 = first.replaceAll("\\s+", "").toLowerCase();
        String str2 = second.replaceAll("|\s+", "").toLowerCase();

        // Check lengths
        if (str1.length() != str2.length()) return false;

        // Convert to char arrays and sort
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Compare sorted arrays
        return Arrays.equals(arr1, arr2);
    }
}