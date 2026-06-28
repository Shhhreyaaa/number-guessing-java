# 🎮 Dialog-Based Number Guessing Game

A polished, dialogue-based **Number Guessing Game** built in Java using standard Swing components (`JOptionPane`).

This project was developed as part of the Oasis Infobyte Java Programming Internship (Task 2).

---

## 🚀 Features

* **Interactive Dialogs**: Smooth, emoji-rich modal dialogues for instructions, hints, input validation, and final scores.
* **Smart Validation**: Handles invalid input formats (e.g. text inputs) and range boundaries (`1` to `100`) gracefully without crashing.
* **Score & Stats Tracking**: 
  - Keeps track of total rounds played, cumulative score, best attempt record, and average attempts per round.
  - Generates final session statistics before closing.
* **Flexible Rounds**: Play as many rounds as you want in a session, or restart the session to reset all statistics.

---

## 🎯 Game Rules & Scoring

1. **Attempts Limit**: You have a maximum of **7 attempts** per round to find the secret number.
2. **Secret Range**: The secret number is randomly generated between **1 and 100** (inclusive).
3. **Scoring Formula**:
   - **On Success**: `100 (Base Points) + (Remaining Attempts * 10 Bonus Points)`
   - **On Failure**: `-10 Points (Penalty)`

---

## 💻 How to Run

### Option 1: Run the Executable JAR
If you have Java installed, you can run the pre-built executable JAR directly from your terminal:
```bash
java -jar NumberGuessingGame.jar
```

### Option 2: Compile & Run from Source
1. Compile the source code:
   ```bash
   javac NumberGuessingGame.java
   ```
2. Run the compiled class file:
   ```bash
   java NumberGuessingGame
   ```

---

## 🛠️ Requirements
* **Java Development Kit (JDK)**: version 8 or higher.
