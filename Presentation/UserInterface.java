package Presentation;

import java.util.Scanner;

public class UserInterface {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=================================================");
        System.out.println(" Java Console Searching & Sorting Program");
        System.out.println("=================================================");

        while (running) {
            System.out.println("\n----------- MAIN MENU -----------");
            System.out.println("1. Perform Searching");
            System.out.println("2. Perform Sorting");
            System.out.println("3. Exit");
            System.out.print("Enter your choice (1-3): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleSearch(scanner);
                    break;
                case "2":
                    handleSort(scanner);
                    break;
                case "3":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }
        scanner.close();
    }

    private static int[] readIntArray(Scanner scanner) {
        System.out.print("Enter a list of integers separated by spaces: ");
        String line = scanner.nextLine().trim();
        String[] parts = line.split("\\s+");
        int[] numbers = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            numbers[i] = Integer.parseInt(parts[i]);
        }
        return numbers;
    }

    private static void printArray(String label, int[] arr) {
        StringBuilder sb = new StringBuilder(label + ": [");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) sb.append(", ");
        }
        sb.append("]");
        System.out.println(sb);
    }

    private static void handleSearch(Scanner scanner) {
        int[] numbers = readIntArray(scanner);

        System.out.println("\nChoose a search algorithm:");
        System.out.println("1. Linear Search");
        System.out.println("2. Binary Search");
        System.out.print("Enter your choice (1-2): ");
        String algoChoice = scanner.nextLine().trim();

        System.out.print("Enter the target value to search for: ");
        int target = Integer.parseInt(scanner.nextLine().trim());

        int result;
        if (algoChoice.equals("1")) {
            result = SearchAlgorithms.linearSearch(numbers, target);
            printArray("Original array (unsorted, as entered)", numbers);
        } else if (algoChoice.equals("2")) {
            int[] sortedForDisplay = SortingAlgorithms.mergeSort(numbers);
            printArray("Array sorted before Binary Search", sortedForDisplay);
            result = SearchAlgorithms.binarySearch(numbers, target);
        } else {
            System.out.println("Invalid search algorithm choice.");
            return;
        }

        if (result == -1) {
            System.out.println("Result: " + target + " was NOT found in the array.");
        } else {
            System.out.println("Result: " + target + " was found at index " + result + ".");
        }
    }

    private static void handleSort(Scanner scanner) {
        int[] numbers = readIntArray(scanner);

        System.out.println("\nChoose a sorting algorithm:");
        System.out.println("1. Bubble Sort");
        System.out.println("2. Selection Sort");
        System.out.println("3. Insertion Sort");
        System.out.println("4. Merge Sort");
        System.out.println("5. Quick Sort");
        System.out.print("Enter your choice (1-5): ");
        String algoChoice = scanner.nextLine().trim();

        int[] sorted;
        String algoName;

        switch (algoChoice) {
            case "1":
                sorted = SortingAlgorithms.bubbleSort(numbers);
                algoName = "Bubble Sort";
                break;
            case "2":
                sorted = SortingAlgorithms.selectionSort(numbers);
                algoName = "Selection Sort";
                break;
            case "3":
                sorted = SortingAlgorithms.insertionSort(numbers);
                algoName = "Insertion Sort";
                break;
            case "4":
                sorted = SortingAlgorithms.mergeSort(numbers);
                algoName = "Merge Sort";
                break;
            case "5":
                sorted = SortingAlgorithms.quickSort(numbers);
                algoName = "Quick Sort";
                break;
            default:
                System.out.println("Invalid sorting algorithm choice.");
                return;
        }

        printArray("Original array", numbers);
        printArray("Sorted array (" + algoName + ")", sorted);
    }
}
