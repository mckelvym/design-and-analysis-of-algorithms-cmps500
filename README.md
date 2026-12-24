# Design and Analysis of Algorithms (CMPS 500) Class Projects

## About

Class projects and files for Design and Analysis of Algorithms (CMPS 500) in the Fall of 2009.

## Context

The textbook was *Fundamentals of Algorithmics* by Gilles Brassard and Paul Bratley. The folders `problem7.12` and `problem7.14` are problems from chapter 7 of this book (divide and conquer).

The Java programs are Eclipse projects for Java 1.6. The sort programs are bash scripts. In 2026, the programs compiled and ran with OpenJDK 17. The sample output below is from these runs.

| Folder | Language | Task |
|---|---|---|
| [sorts](sorts) | bash | Insertion sort and selection sort, with each step shown |
| [problem7.12](problem7.12) | Java | Find an index i with T[i] = i in a sorted array, in O(log n) |
| [problem7.14](problem7.14) | Java | Sort an array of two sorted halves in place |
| [zero_one_knapsack](zero_one_knapsack) | Java | 0/1 knapsack problem by dynamic programming |

## sorts

[insertion_sort.sh](sorts/insertion_sort.sh) and [selection_sort.sh](sorts/selection_sort.sh) sort the integers that you give as arguments. They show the array and the variables after each step. Each script clears the terminal first.

```sh
./insertion_sort.sh 5 2 4 1
```

The last line of the output is `Array = [ 1 2 4 5 ]`.

## Problem 7.12

The problem: T is a sorted array of distinct integers, and some can be negative. Find an index i with T[i] = i, if one exists. The algorithm must take O(log n) time in the worst case.

[Main.java](problem7.12/src/Main.java) uses a recursive binary search. The array starts at index 1, so `T[0]` is not used. The result is 0 when no such index exists. The program shows each search range.

```sh
cd problem7.12
javac -d out src/*.java && java -cp out Main
```

For the array in the code, the last line of the output is `Found: 2`.

## Problem 7.14

[Main.java](problem7.14/src/Main.java) sorts, in place, an array whose two halves are each sorted. `T[0]` is not used. The `main` method is empty. [MainTest.java](problem7.14/src/MainTest.java) has four JUnit tests.

```sh
cd problem7.14
javac -cp junit-4.7.jar -d out src/*.java
java -cp junit-4.7.jar:out junit.textui.TestRunner MainTest
```

Known limitation: two of the four tests pass. `test1` and `test4` stop with `ArrayIndexOutOfBoundsException`.

## 0/1 knapsack

[Main.java](zero_one_knapsack/src/Main.java) fills the dynamic programming table for the 0/1 knapsack problem. Each row is an object, and each column is a capacity from 0 to the maximum. Then the program shows the full table, and the table again in three parts.

```sh
cd zero_one_knapsack
javac -d out src/*.java && java -cp out Main
```

Known limitation: the code sets row 0 to 1 for each capacity above 0. This is correct only for the first data set in the code (commented out), where object 0 has weight 1 and value 1. For the data set in use (capacity 46), the table gives 66. The best value is 69 (weights 8, 8, 15 and 15).
