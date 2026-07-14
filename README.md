# Java Console Searching & Sorting Program

A console-based Java application that lets the user search or sort a list of
integers from a menu. The program keeps running until the user chooses to
exit.

## Project Structure

```
Presentation/
├── UserInterface.java      # Main class — menu, input, output
├── SearchAlgorithms.java   # Linear Search, Binary Search
├── SortingAlgorithms.java  # Bubble, Selection, Insertion, Merge, Quick Sort
└── README.md
```

| Class | Responsibility |
|---|---|
| `UserInterface` | Displays the menu, reads user input, prints results. Contains `main()`. |
| `SearchAlgorithms` | Contains `linearSearch()` and `binarySearch()`. |
| `SortingAlgorithms` | Contains `bubbleSort()`, `selectionSort()`, `insertionSort()`, `mergeSort()`, `quickSort()`. |

## How to Compile & Run

Make sure all three `.java` files are in the same folder.

```bash
javac UserInterface.java SearchAlgorithms.java SortingAlgorithms.java
java UserInterface
```

**VS Code / IntelliJ:** open the folder, then run `UserInterface.java` — the
other two classes compile automatically since `UserInterface` references them.

## How to Use

```
1. Perform Searching
2. Perform Sorting
3. Exit
```

- **Perform Searching** — enter a list of integers, choose Linear or Binary
  Search, then enter a target value. Binary Search automatically sorts a
  copy of the list first, since it requires sorted data to work correctly.
- **Perform Sorting** — enter a list of integers, choose one of the five
  sorting algorithms, and the sorted result is printed.
- **Exit** — ends the program.

### Example

```
Enter your choice (1-3): 2
Enter a list of integers separated by spaces: 8 3 9 1 5 2 7

Choose a sorting algorithm:
1. Bubble Sort
2. Selection Sort
3. Insertion Sort
4. Merge Sort
5. Quick Sort
Enter your choice (1-5): 1
Original array: [8, 3, 9, 1, 5, 2, 7]
Sorted array (Bubble Sort): [1, 2, 3, 5, 7, 8, 9]
```

## Algorithms Implemented

| Type | Algorithm | Time Complexity |
|---|---|---|
| Search | Linear Search | O(n) |
| Search | Binary Search | O(log n) — requires sorted data |
| Sort | Bubble Sort | O(n²) |
| Sort | Selection Sort | O(n²) |
| Sort | Insertion Sort | O(n²) |
| Sort | Merge Sort | O(n log n) |
| Sort | Quick Sort | O(n log n) average, O(n²) worst case |

## Design Notes

- All algorithm methods are `static` — they take data in and return data
  out, with no dependency on instance state.
- Sorting methods return a **new** array rather than modifying the input in
  place, so the caller's original array is never silently changed.
- `binarySearch()` sorts a defensive copy of the array internally, so
  calling it never reorders the array the user typed in.

## Known Limitations

- No input validation: entering non-numeric text will throw a
  `NumberFormatException` and stop the program. Wrapping the parsing calls
  in try/catch would be the next improvement.

## Requirements

- Java 17 or newer (tested on OpenJDK 21)