# ⚽ Football Player Selection

A Java-based optimization project that compares Dynamic Programming
and Greedy algorithms for football player selection under budget
constraints.

## 📌 Project Overview

The objective of this project is to maximize the total rating of
selected football players while staying within a limited transfer
budget.

The problem is modeled as a variation of the Multiple-Choice
Knapsack Problem (MCKP).

### Constraints

- At most one player can be selected for each position.
- The total cost cannot exceed the available budget.
- Positions may remain unfilled.
- The total rating of selected players should be maximized.

## 🧠 Algorithms

### Dynamic Programming (DP)

The Dynamic Programming approach uses a bottom-up tabulation
technique to find the optimal solution.

For each position, the algorithm evaluates two possibilities:

- Skipping the current position.
- Selecting one affordable player from the current position.

A two-dimensional DP table stores the maximum achievable ratings,
while a second table records player selections for backtracking.

### Greedy Algorithm

The Greedy algorithm sorts players in descending order according
to their rating-to-price ratio.

$$
Ratio = \frac{Rating}{Price}
$$

A player is selected when:

- The corresponding position is available.
- The player's price does not exceed the remaining budget.

This approach reduces computational cost but does not guarantee
an optimal solution.

## 📊 Complexity Analysis

| Algorithm | Time Complexity | Space Complexity | Optimal Solution |
|---|---|---|---|
| Dynamic Programming | O(N × K × X) | O(N × X) | Guaranteed |
| Greedy | O(M log M) | O(M + N) | Not Guaranteed |

### Parameters

- **N** — Number of positions
- **K** — Number of candidate players per position
- **X** — Available budget
- **M** — Total number of candidate players (N × K)

## 📈 Experimental Results

Both algorithms were evaluated using the same dataset and input
parameters. Execution times were averaged over five runs.

### Experiment Configuration

| Parameter | Value |
|---|---:|
| Available Budget | 100,000 |
| Number of Positions | 10 |
| Players per Position | 10 |
| Total Candidate Players | 100 |

### Performance Comparison

| Metric | Dynamic Programming | Greedy |
|---|---:|---:|
| Total Rating | **710** | 637 |
| Total Cost | 99,948 | 88,231 |
| Remaining Budget | 52 | 11,769 |
| Selected Players | 9 | 8 |
| Average Runtime | 35.633 ms | **3.452 ms** |

### Execution Time Measurements

| Run | Dynamic Programming (ms) | Greedy (ms) |
|---|---:|---:|
| 1 | 39.511 | 3.581 |
| 2 | 33.955 | 3.312 |
| 3 | 29.945 | 3.109 |
| 4 | 36.825 | 3.766 |
| 5 | 37.927 | 3.493 |
| **Average** | **35.633** | **3.452** |

Execution times were measured using `System.nanoTime()`,
excluding file reading and console output.

### Key Findings

- Dynamic Programming achieved 73 additional rating points.
- Greedy was approximately 10.3 times faster in this experiment.
- Dynamic Programming achieved the optimal solution.
- Greedy selected fewer players due to its local decisions.

## 📂 Project Structure

| File | Description |
|---|---|
| Player.java | Represents player attributes |
| PlayerDataReader.java | Reads and groups CSV data |
| DynamicProgramming.java | Implements the DP algorithm |
| GreedyAlgorithm.java | Implements the Greedy algorithm |
| QualityPlayerSelection.java | Main program and runtime measurements |
| input.csv | Input dataset |

## 🛠️ Technologies and Concepts

- Java 21
- Object-Oriented Programming
- Dynamic Programming
- Greedy Algorithms
- Multiple-Choice Knapsack Problem
- Backtracking
- Java Collections Framework
- Algorithm Complexity Analysis
- Performance Measurement
- CSV File Processing

## 🚀 How to Run

### Prerequisites

- Java Development Kit (JDK 21 recommended)

### Compile

```bash
javac *.java
```

### Run

```bash
java QualityPlayerSelection input.csv
```

### Example Input

```text
Enter the amount to spend (X): 100000
Enter the number of positions (N): 10
Enter the number of players per position (K): 10
```

### Example Output

```text
DP results:
Total ratings: 710
Total cost: 99948

Greedy results:
Total ratings: 637
Total cost: 88231
```

## 📄 Input Format

The program accepts a UTF-8 encoded, comma-separated CSV file
with the following structure:

```csv
Name,Position,Rating,Price
Player A,1,88,10000
Player B,1,90,11250
Player C,2,78,9500
Player D,2,86,14000
```

## 🎯 Conclusion

The experimental results demonstrate the trade-off between
solution quality and computational efficiency.

Dynamic Programming is suitable when finding the optimal solution
is essential, while the Greedy approach provides a faster
alternative when computational efficiency is prioritized.

## 👤 Author

**Şule Türkoğlu**

Artificial Intelligence Engineering

Adana Alparslan Türkeş Science and Technology University
