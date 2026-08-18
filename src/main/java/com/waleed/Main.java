package com.waleed;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        /*
        Q8
         */

        Scanner userInput8 = new Scanner(System.in);

        System.out.print("Enter the number of Fibonacci terms to generate: ");
        int terms = userInput8.nextInt();

        System.out.println("Fibonacci sequence with " + terms + " terms:");

        generateFibonacci(terms);

        /*
        Q7
         */

        Scanner userInput7 = new Scanner(System.in);

        System.out.print("Enter a password: ");
        String password = userInput7.nextLine();

        int totalScore = checkLength(password)
                + checkSpecialCharacters(password)
                + checkUpperCaseLowerCase(password);

        if (totalScore >= 8) {
            System.out.println("Password is strong.");
        } else if (totalScore >= 5) {
            System.out.println("Password is moderately strong.");
        } else {
            System.out.println("Password is weak.");
        }

        /*
        Q6
         */

        Scanner userInput6 = new Scanner(System.in);

        System.out.print("Enter the minimum value of the range: ");
        int min = userInput6.nextInt();

        System.out.print("Enter the maximum value of the range: ");
        int max = userInput6.nextInt();

        System.out.print("Enter the number of random numbers to generate: ");
        int count = userInput6.nextInt();

        System.out.println("Random numbers within the specified range:");

        generateAndPrintRandoms(min, max, count);

        /*
        Q1
        */

        String[] dictionary = {"cat", "dog", "red", "is", "am"};

        ArrayList<String> longest = findLongestWords(dictionary);
        System.out.println("\nLongest words: " + longest);
        System.out.println("=========================================");

        /*
        Q2
         */

        int[] numbers = {1, 1, 1, 3, 3, 5};

        System.out.println("3 occurs " + countElement(numbers, 3) + " times");
        System.out.println("1 occurs " + countElement(numbers, 1) + " times");
        System.out.println("9 occurs " + countElement(numbers, 9) + " time");
        System.out.println("=========================================");

        /*
        Q3
         */

        int[] numbers1 = {1, 4, 17, 7, 25, 3, 100};
        int k = 3;

        System.out.println(k + " largest elements of the said array are:");
        printKLargest(numbers1, k);

        /*
        Q4
         */

        int[] numbers2 = {5, 4, 3, 2, 1};

        reverseArray(numbers2);

        System.out.println("Reversed Array:");
        for ( int num : numbers2 ) {
            System.out.print(num + " ");
        }
        System.out.println("\n=========================================");

        /*
        Q5
         */

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int size = input.nextInt();
        int[] arr = new int[size];
        boolean isElementsEntered = false;

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Accept elements of an array");
            System.out.println("2. Display elements of an array");
            System.out.println("3. Search the element within array");
            System.out.println("4. Sort the array");
            System.out.println("5. To Stop");
            System.out.print("Choose an option (1-5): ");

            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    acceptElements(arr, input);
                    isElementsEntered = true;
                    break;

                case 2:
                    if (!isElementsEntered) {
                        System.out.println("Please enter array elements first (Option 1).");
                    } else {
                        displayElements(arr);
                    }
                    break;

                case 3:
                    if (!isElementsEntered) {
                        System.out.println("Please enter array elements first (Option 1).");
                    } else {
                        System.out.print("Enter the element to search: ");
                        int target = input.nextInt();
                        searchElement(arr, target);
                    }
                    break;

                case 4:
                    if (!isElementsEntered) {
                        System.out.println("Please enter array elements first (Option 1).");
                    } else {
                        sortArray(arr);
                        System.out.println("Array sorted successfully!");
                    }
                    break;

                case 5:
                    System.out.println("Exiting program. Goodbye!");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please choose between 1 and 5.");
            }
        }
    }

    public static ArrayList<String> findLongestWords(String[] words) {
        ArrayList<String> result = new ArrayList<>();

        int maxLength = words[0].length();

        for ( int i = 1; i < words.length; i++ ) {
            if (words[i].length() > maxLength) {
                maxLength = words[i].length();
            }
        }

        for ( int i = 0; i < words.length; i++ ) {
            if (words[i].length() == maxLength) {
                result.add(words[i]);
            }
        }
        return result;
    }

    //==================================================================================

    public static int countElement(int[] arr, int target) {
        int count = 0;

        for ( int i = 0; i < arr.length; i++ ) {
            if (arr[i] == target) {
                count++;
            }
        }
        return count;
    }

    //====================================================================================

    public static void printKLargest(int[] arr, int k) {
        Arrays.sort(arr);

        for ( int i = arr.length - 1; i >= arr.length - k; i-- ) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("\n=========================================");
    }

    //=====================================================================================

    public static void reverseArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    //=======================================================================================

    public static void acceptElements(int[] arr, Scanner input) {
        System.out.println("Enter " + arr.length + " elements:");
        for ( int i = 0; i < arr.length; i++ ) {
            System.out.print("Element " + (i + 1) + ": ");
            arr[i] = input.nextInt();
        }
        System.out.println("Elements added successfully!");
    }

    public static void displayElements(int[] arr) {
        System.out.println("Array elements: " + Arrays.toString(arr));
    }

    public static void searchElement(int[] arr, int target) {
        boolean found = false;
        for ( int i = 0; i < arr.length; i++ ) {
            if (arr[i] == target) {
                System.out.println("Element " + target + " found at index " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Element " + target + " not found in the array.");
        }
    }

    public static void sortArray(int[] arr) {
        Arrays.sort(arr);
    }

    //=================================================================================


    public static void generateAndPrintRandoms(int min, int max, int count) {
        Random rand = new Random();

        for ( int i = 0; i < count; i++ ) {
            int randomNum = rand.nextInt((max - min) + 1) + min;

            System.out.print(randomNum);

            if (i < count - 1) {
                System.out.print(" - ");
            }
        }
        System.out.println();
    }

    //==================================================================================


    public static int checkLength(String password) {
        int length = password.length();
        if (length >= 8) {
            return 3;
        } else if (length >= 6) {
            return 2;
        } else {
            return 0;
        }
    }

    public static int checkSpecialCharacters(String password) {
        boolean hasSpecial = !password.matches("[a-zA-Z0-9]*");
        if (hasSpecial) {
            return 2;
        } else {
            return 0;
        }
    }

    public static int checkUpperCaseLowerCase(String password) {
        boolean hasUpper = false;
        boolean hasLower = false;

        for ( int i = 0; i < password.length(); i++ ) {
            char ch = password.charAt(i);
            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            } else if (Character.isLowerCase(ch)) {
                hasLower = true;
            }
        }

        if (hasUpper && hasLower) {
            return 3;
        } else {
            return 0;
        }
    }

    //========================================================================

    public static void generateFibonacci(int n) {
        if (n <= 0) {
            return;
        }

        long t1 = 0, t2 = 1;

        for ( int i = 1; i <= n; i++ ) {
            System.out.print(t1 + " ");

            // حساب الحد التالي
            long sum = t1 + t2;
            t1 = t2;
            t2 = sum;
        }
        System.out.println();
    }
}