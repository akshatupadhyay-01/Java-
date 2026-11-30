# 🏆 Sports Tournament Ranking System

A Java-based DSA project that manages sports teams, records match results, calculates tournament points, and generates rankings using **Heap Sort and Quick Sort**.

## 📌 Project Overview

The Sports Tournament Ranking System is designed to manage teams participating in a sports tournament. It stores team details using arrays, updates match results, calculates points, and displays team rankings using two different sorting algorithms.

## 🚀 Features

- Add new teams to the tournament.
- Display all registered teams.
- Update match results (Win, Loss, Draw).
- Automatically calculate tournament points.
- Generate rankings using Heap Sort.
- Generate rankings using Quick Sort.
- Display the tournament leaderboard.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **IDE:** Visual Studio Code
- **Data Structure:** Array
- **Algorithms:** Heap Sort and Quick Sort
- **Version Control:** Git and GitHub

## 📚 DSA Concepts Implemented

### 1. Array
An array is used to store team information such as team name, matches played, wins, losses, draws, and points.

### 2. Heap Sort
Heap Sort is implemented using a Min Heap to arrange teams in descending order of points.

**Time Complexity:** O(n log n)

### 3. Quick Sort
Quick Sort uses the partition technique to arrange teams according to their points.

**Time Complexity:**
- Best Case: O(n log n)
- Average Case: O(n log n)
- Worst Case: O(n²)

## 🏅 Points System

| Match Result | Points |
|---|---:|
| Win | 2 |
| Draw | 1 |
| Loss | 0 |

## 📂 Project Structure

```text
Sports-Tournament-Ranking-System/
│
├── SportsTournament.java
└── README.md
```

## ⚙️ How to Run the Project

### Step 1: Clone the Repository

```bash
git clone YOUR_REPOSITORY_URL
```

### Step 2: Open the Project Folder

Open the downloaded folder in Visual Studio Code.

### Step 3: Compile the Java Program

```bash
javac SportsTournament.java
```

### Step 4: Run the Project

```bash
java SportsTournament
```

## 🖥️ Main Menu

```text
================================
 SPORTS TOURNAMENT RANKING SYSTEM
================================

1. Add Team
2. Display All Teams
3. Update Match Result
4. Heap Sort Ranking
5. Quick Sort Ranking
6. Exit

Enter Your Choice:
```

## 📊 Algorithm Complexity

| Operation | Time Complexity |
|---|---|
| Add Team | O(n) |
| Display Teams | O(n) |
| Update Match Result | O(n) |
| Heap Sort | O(n log n) |
| Quick Sort (Average) | O(n log n) |
| Quick Sort (Worst) | O(n²) |

## 🎯 Project Objectives

- Understand the practical implementation of arrays.
- Implement Heap Sort and Quick Sort algorithms.
- Learn how sorting algorithms are used in real-world applications.
- Manage tournament data efficiently.
- Compare different sorting techniques.

## 🔮 Future Improvements

- Add a graphical user interface using Java Swing.
- Add database connectivity.
- Implement team-wise match scheduling.
- Add tie-breaking rules for teams with equal points.
- Generate tournament reports.

## 👨‍💻 Author

**Developed as a Data Structures and Algorithms (DSA) project using Java.**

## 📄 License

This project is created for educational and academic purposes.
