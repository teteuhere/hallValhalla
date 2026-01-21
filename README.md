# 🪓 HailValhalla

> **"Victory or Valhalla!"**

**HailValhalla** is a Java console application designed to classify warriors based on their combat experience. It takes user input regarding their battle history and uses a specialized utility logic to assign a rank, ranging from **Cubborn** to **Radiant**.

---

## 📋 Features

* **Interactive Console UI:** Accepts warrior name and battle statistics via standard input.
* **Rank Logic Engine:** Automatically calculates rank based on specific numerical ranges.
* **Modular Design:** Separates the main application flow from the business logic using a `utils` package.
* **Robust Code:** Implements private constructors in utility classes to prevent instantiation (SonarQube compliant).

---

## 🛠️ Technologies

* **Language:** Java (JDK 8+)
* **Input Handling:** `java.util.Scanner`
* **Architecture:** Modular Package Structure (`com.theo.hailValhalla`)

---

## 🏆 The Rank System

The application evaluates the number of battles and assigns a rank based on the following tier list:

| Battles Count | Rank Title |
| --- | --- |
| **< 1,000** | Cubborn |
| **1,000 - 2,000** | 🥉 Bronze |
| **2,001 - 5,000** | 🥈 Silver |
| **5,001 - 8,000** | 🥇 Gold |
| **8,001 - 10,000** | 💎 Platinum |
| **> 10,000** | ✨ Radiant |

---

## 🚀 How to Run

### 1. Project Structure

Ensure your files are arranged in the following folder structure to match the package names:

```text
src/
└── com/
    └── theo/
        └── hailValhalla/
            ├── Application.java
            └── utils/
                └── Battle.java

```

### 2. Compilation

Open your terminal/command prompt in the `src` folder and run:

```bash
javac com/theo/hailValhalla/Application.java com/theo/hailValhalla/utils/Battle.java

```

### 3. Execution

Run the application using the fully qualified name:

```bash
java com.theo.hailValhalla.Application

```

---

## 💻 Code Overview

### `Application.java`

The entry point of the program. It handles the "Frontend" of the console:

1. Initializes the System.
2. Captures user input (`name` and `battles`).
3. Delegates the calculation to the `Battle` class.

### `Battle.java` (Utils)

A pure utility class containing the logic.

* **Static Method:** `checkBattles(int battle)` processes the data without needing an object instance.
* **Private Constructor:** Prevents `new Battle()` calls, keeping the memory footprint minimal and the code clean.

---

## 📝 Example Output

```text
System Online

What is your name warrior?
> Ragnar

Tell me warrior, the ammount of battles you had?
> 6500

Hail the warrior Ragnar!
With 6500 , you are Gold!

```
