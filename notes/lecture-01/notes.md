# Lecture 01 — Java Basics (Output, Variables, Operators, Input, Data Types)

> Cleaned-up notes from the lecture transcript. Class rules, chit-chat, and promo talk have been removed.
> The raw transcript is saved in `transcript-raw.md`.

---

## Table of Contents

1. [Why Do We Code?](#1-why-do-we-code)
2. [Setup: JDK + IntelliJ IDEA](#2-setup-jdk--intellij-idea)
3. [First Program](#3-first-program)
4. [Next Line: `print` vs `println` vs `\n`](#4-next-line-print-vs-println-vs-n)
5. [Printing Numbers vs Printing Text](#5-printing-numbers-vs-printing-text)
6. [Variables](#6-variables)
7. [Arithmetic Operators & Basic Data Types](#7-arithmetic-operators--basic-data-types)
8. [Comments](#8-comments)
9. [Program: Area of a Circle](#9-program-area-of-a-circle)
10. [Variable Naming Rules](#10-variable-naming-rules)
11. [Taking Input from the User (Scanner)](#11-taking-input-from-the-user-scanner)
12. [Modulus Operator `%`](#12-modulus-operator-)
13. [Division with Different Data Types](#13-division-with-different-data-types)
14. [`char` Data Type, ASCII Values & Typecasting](#14-char-data-type-ascii-values--typecasting)
15. [Operator Precedence (BODMAS in Java)](#15-operator-precedence-bodmas-in-java)
16. [Compound Assignment, Increment & Decrement Operators](#16-compound-assignment-increment--decrement-operators)
17. [True / False Statements](#17-true--false-statements)
18. [Relational Operators & `boolean` Data Type](#18-relational-operators--boolean-data-type)
19. [Homework Summary](#19-homework-summary)
20. [Quick Revision Cheat Sheet](#20-quick-revision-cheat-sheet)

---

## 1. Why Do We Code?

- We learn programming to **automate tasks**: you set something up once and it keeps doing the work for you.
- **Examples:**
  - An **alarm** is a program that runs and rings at 6:00 AM.
  - Search "area of circle" on Google and you get a calculator box. Type a radius and the area appears instantly. That box is a small program.
  - Unit converters (USD to INR) and formula solvers work the same way.
- **Motivating idea:** calculating the percentage of 100 students by hand is slow. A small program where you type 5 marks, press Enter, and get the percentage saves a lot of time.
- In this lecture we'll write small programs like these, including **area of a circle**.

**Prerequisites:** a laptop or desktop (not an iPad) and basic computer usage.

---

## 2. Setup: JDK + IntelliJ IDEA

You need to install two things.

### 2.1 JDK (Java Development Kit)

- Google "JDK download" and open the **Oracle** website.
- Pick the installer for your system:

| System | Download |
|---|---|
| Windows | **x64 Installer** |
| MacBook with Apple Silicon (M1/M2/M3/M4) | **ARM64 DMG** |
| Older Intel MacBook | **x64 DMG** |
| Linux | Choose the matching package |

- Install it with Next → Next → Accept.
- **Which version?** Download the **latest** one (e.g., JDK 24). Older versions like 8 or 11 mainly matter when a team has to share one stable version. For DSA code, any recent version is fine.

### 2.2 IntelliJ IDEA Community Edition

- Go to the JetBrains website, scroll down, and download **Community Edition**. It is free.
- **Don't download Ultimate.** It's paid, and we don't need its extra features.
- Choose **Apple Silicon** for M-series Macs or **x64** for Windows.
- VS Code also works if Java runs properly in it for you.

### 2.3 Creating a Project

1. Open IntelliJ IDEA and click **New Project**.
2. Name it, for example `Taiyari_DSA_Java_1`.
3. Location: Desktop or any folder.
4. Language: **Java**. Select your installed JDK.
5. Leave "Git repository" unchecked for now.
6. "Add sample code" is optional.
7. Click **Create**.

### 2.4 Project Structure

```
Taiyari_DSA_Java_1/
└── src/                  ← source folder (all code goes here)
    ├── basic_chije/      ← package = folder
    │   ├── HelloYashika.java
    │   └── ...
    ├── if_else/
    └── loops/
```

- **`src`** is the source folder.
- A **package** is a folder. Right-click `src` → New → Package.
- A **Java class** is a file with the `.java` extension. Right-click a package → New → Java Class.
- Packages and files you create in IntelliJ **show up as real folders and files on disk**.
- Make **one package per topic** (basics, if-else, loops, patterns, ...) to keep things organized.
- ⚠️ **Avoid spaces** in folder and file names. File names must never contain spaces.

---

## 3. First Program

```java
package basic_chije;              // which folder (package) this file belongs to

public class HelloYashika {       // class name = file name (HelloYashika.java)
    public static void main(String[] args) {
        System.out.println("Hello Yashika");
    }
}
```

### Understanding the parts (for now)

| Part | Meaning for now |
|---|---|
| `package basic_chije;` | Tells you which folder the file is in |
| `public class HelloYashika` | Treat it as the **file name**. `public` and `class` are explained in OOP later |
| `public static void main(String[] args)` | The **main method**. For now, **all your code goes inside its curly braces** |
| `System.out.println(...)` | Prints something to the output screen |
| `;` | A semicolon ends a statement. Almost every statement needs one |

> `static`, `String[] args`, `void`, and `class` will be covered in OOP. For now, write this structure every time.

### Types of Brackets

| Symbol | Name |
|---|---|
| `( )` | Round brackets / **parentheses** |
| `[ ]` | **Square** brackets |
| `{ }` | **Curly** braces / brackets |

When you type `{`, IntelliJ adds the matching `}` automatically and puts the cursor between them.

### IntelliJ Shortcuts

| Type | Expands to |
|---|---|
| `psvm` or `main` + Enter | `public static void main(String[] args) { }` |
| `sout` + Enter | `System.out.println();` |

> ⚠️ These shortcuts come from **IntelliJ, not Java**. In interviews and exams you may have to write code in a plain editor like MS Word, so **learn the full syntax by heart**. (*Syntax* means the exact way code must be written.)

### Running the Program

- Click the **green Run arrow** (▶) next to `main` or at the top.
- The output appears in the bottom panel, followed by `Process finished with exit code 0`.
- Change the text inside the quotes and run again to see the new output.

---

## 4. Next Line: `print` vs `println` vs `\n`

### Problem

```java
System.out.print("Hello Kirti");
System.out.print("Hello Sumit");
```

Output:
```
Hello KirtiHello Sumit
```

The two texts stick together. Java doesn't move to a new line just because you wrote the next statement on a new line. You have to tell it to.

### Way 1: `println` (print line)

```java
System.out.println("Hello Kirti");   // prints, THEN moves to the next line
System.out.print("Hello Sumit");
```

Output:
```
Hello Kirti
Hello Sumit
```

- `println` means: **print this first, then move to the next line**. Anything printed afterward appears on the next line.

### Way 2: Escape sequence `\n`

```java
System.out.print("Hello Kirti\n");
System.out.print("Hello Rishika\nand Karan");
```

Output:
```
Hello Kirti
Hello Rishika
and Karan
```

- `\n` inside a string starts a **new line** at that exact spot. It's called an **escape sequence**.
- `println("X")` and `print("X\n")` have the **same effect**.
- Usually we just use `println`.

### Slashes

| Symbol | Name | Where on keyboard |
|---|---|---|
| `/` | **Forward slash** | Near right Shift |
| `\` | **Backslash** | Above Enter |

---

## 5. Printing Numbers vs Printing Text

```java
System.out.println("69 + 1");   // Output: 69 + 1   (text, printed as it is)
System.out.println(69 + 1);     // Output: 70       (number, math is done)
System.out.println(420);        // Output: 420
```

- Anything in **double quotes** is **text**, called a **String** (a "piece of text"). Java prints it exactly as written and does no math.
- A number written **without quotes** is treated as a **number**, so Java evaluates the expression.

### Joining (concatenating) with `+`

```java
int x = 5, y = 20;
System.out.println(x + y);           // 25       (number + number = addition)
System.out.println(x + " " + y);     // 5 20     (" " is a space; spaces also print)
System.out.println(x + "Raghav" + y);// 5Raghav20
```

- **number + number** gives **addition**.
- **number + string** **appends** (joins) them, with no addition.
- `" "` isn't empty. It contains a space, and a space is printed too.

---

## 6. Variables

### What is a variable?

- In maths, `x`, `y`, `a`, `b` are variables. In `x² − 5x + 6 = 0`, `x` can be 2 or 3.
- In programming, a **variable is a container (box) that holds a value**.
- Why do we need them? Coding isn't just printing (MS Word can do that) or evaluating expressions (a calculator can do that). Real programs handle lots of data, and we must **store and manage it properly**. Data Structures come later.

### Creating a variable

```java
int x = 5;                  // make a box named x that stores an integer, and put 5 in it
System.out.println(x);      // 5
System.out.println(x + 7);  // 12
```

- `int` means integer type. **A space between `int` and `x` is mandatory.**
- Spaces around `=` are optional, but one space on each side looks neat.

### Declaration vs Initialization

```java
int y;        // DECLARATION     → a box named y is created
y = 20;       // INITIALIZATION  → value 20 is put into y

int z = 30;   // declaration + initialization together
```

### Updating (re-assigning) a variable

```java
int x = 5;
System.out.println(x);   // 5
x = 7;                   // update: no "int" again!
System.out.println(x);   // 7
```

- ✅ **Declare only once.** Writing `int x = 7;` again gives a "variable already defined" error.
- ✅ **Assign as many times as you want.**
- ❌ **You must declare before using.** Otherwise: `error: cannot find symbol — variable x`.

### Code runs line by line

```java
int x = 5;
System.out.println(x);        // 5
x = 7;
System.out.println("Shubham");// Shubham
System.out.println(x);        // 7
```

Output:
```
5
Shubham
7
```

Java executes the code inside `main` **from top to bottom, one line at a time**. Changing `x` to 7 doesn't affect what was already printed.

### Declaring multiple variables in one line

```java
int x, y;          // both declared
int a = 5, b = 2;  // both declared + initialized
```

### ⭐ The assignment operator `=` (very important)

`=` in programming **does not mean "equal"** as it does in maths.

```
a = b   →   "Put the VALUE of b INTO a"   (right side → left side)
```

```java
int a = 5;
int b = 6;
a = b;      // a becomes 6. b stays 6. (Not "both become 5".)
```

#### Why `x = x + 2` makes sense

```java
int x = 7;
x = x + 2;              // mathematically wrong, but valid in code
System.out.println(x);  // 9
```

How Java runs it:
1. **Calculate the right-hand side first:** `x + 2` → `7 + 2` → `9`.
2. **Store it in the left side:** `x` becomes `9`.
3. The old value `7` is **overwritten** and gone.

`x * 5` on a line by itself does nothing. It computes 35 and throws it away. You must **store** the result with `x = x * 5;`.

#### Trace example

```java
int x = 7;
System.out.println(x);   // 7
x = x - 2;
System.out.println(x);   // 5
x = x + 20;
System.out.println(x);   // 25
x = x - 30;
System.out.println(x);   // -5   (negatives work)
x = x * 10;
System.out.println(x);   // -50
x = x / 25;
System.out.println(x);   // -2
```

---

## 7. Arithmetic Operators & Basic Data Types

| Operator | Meaning | Example (`x = 39`, `y = 10`, both `int`) |
|---|---|---|
| `+` | Addition | `x + y` → `49` |
| `-` | Subtraction | `x - y` → `29` |
| `*` | Multiplication (the star above 8) | `x * y` → `390` |
| `/` | Division | `x / y` → **`3`** (not 3.9!) |
| `%` | Modulus (remainder) | [Covered below](#12-modulus-operator-) |

```java
int x = 39, y = 10;
System.out.println(x + y);  // 49
System.out.println(x - y);  // 29
System.out.println(x * y);  // 390
System.out.println(x / y);  // 3
```

### ⭐ Integer division: `int / int` gives `int`

- An operation between two integers **always gives an integer**.
- The decimal part is **cut off (truncated), not rounded**.
  - `39 / 10` = 3.9 → **3** (not 4)
  - `50 / 8` = 6.25 → **6**
  - `5 / 2` = 2.5 → **2**
  - Even 3.99 would become **3**.

### Data types

A **data type** tells Java what kind of data a variable stores.

| Data type | Stores | Example |
|---|---|---|
| `int` | Integers: …, -2, -1, 0, 1, 2, … | `int age = 20;` |
| `double` | Decimal / real numbers | `double pi = 3.14159;` |
| `float` | Decimal numbers (less precise) | `float f = 3.14f;` (needs `f` suffix) |
| `char` | A single character | `char ch = 'a';` |
| `boolean` | `true` / `false` | `boolean flag = true;` |

- **`float` vs `double`:** `double` stores **more decimal places** (more precise), and `float` needs an annoying `f` at the end.
- 👉 **In Java, always use `double` for decimals.**

```java
double x = 39, y = 10;
System.out.println(x + y);  // 49.0
System.out.println(x - y);  // 29.0
System.out.println(x * y);  // 390.0
System.out.println(x / y);  // 3.9   ✅ now correct
```

> Java's basic syntax and logic are almost the **same as C/C++**. Knowing one makes the others easy.

---

## 8. Comments

A **comment** is a note inside your code. The **compiler ignores it**, so it is never executed.

**Why use comments?** They make code **readable**, explain what's happening to others and to future you, and help you avoid getting lost in your own code.

### Single-line comment: `//`

```java
System.out.println(69 + 1);    // this is a number
System.out.println("69 + 1");  // this is text
// System.out.println("This line will NOT run");
```

Everything after `//` on that line is ignored.

### Multi-line comment: `/* ... */`

```java
/*
   Everything between these
   markers is a comment
*/
```

### Shortcut (recommended)

- **Windows:** `Ctrl + /`
- **Mac:** `Cmd + /`
- Put the cursor anywhere on a line, or **select several lines**, and press the shortcut to comment them. Press it again to **uncomment**.
- This is easier than typing `/* */`, which we'll rarely use.

---

## 9. Program: Area of a Circle

**Formula:** Area = πr² = π × r × r

```java
public class AreaOfCircle {
    public static void main(String[] args) {
        double r = 3.8;                   // radius
        double area = 3.14 * r * r;
        System.out.println(area);         // ≈ 45.34
    }
}
```

### Key points

- **Why use a variable for the radius?** If the radius changes, you edit **one place** and every use updates. That's the point of programming: you don't rewrite the formula each time.
- Multiplying several values works: `4 * 6 * 3` → `72`.
- **Don't put the formula in quotes.** It would print as text.
- **Precision of π matters**, especially for larger radii (r = 9):

| π used | Area |
|---|---|
| `3.14` | 254.34 |
| `3.1415` | 254.46 |
| `3.141592` | 254.468… (matches Google) |

> Java also has a built-in `Math.PI`, which will be covered later.

- **Why is the result a decimal even with `int r`?** `3.14` is a `double`, and **double × int gives double**. The decimal type takes priority.
- If `r` is `int` but `area` is also `int`, you'll get an **error**, because a decimal can't be stored in an `int`. So make both `double`.
- **Meaningful variable names** such as `radius` and `area` are better than `r` and `a`.

---

## 10. Variable Naming Rules

`int x = 5;` → `x` is the **variable name**. You can name variables almost anything, like `int raghav = 100;` or `int sumit = 100, guddu = 99;`, but there are rules.

### Rules

| # | Rule | Valid ✅ | Invalid ❌ |
|---|---|---|---|
| 1 | Must **start with** a letter (a–z, A–Z), underscore `_`, or dollar `$` | `x1`, `_basic`, `$x` | `1x`, `420` |
| 2 | **Digits** are allowed anywhere **except the first character** | `x1`, `x14y`, `r420`, `_420` | `4ab` |
| 3 | The **only special characters** allowed are `_` and `$` | `x_3`, `x$`, `$x` | `raghav-garg`, `a@b`, `a#b`, `raghav's` |
| 4 | **No spaces** (and avoid commas) | `geeksforgeeks` | `geeks for geeks`, `raghav,garg` |
| 5 | Can't be a **reserved keyword** | `INT`, `Public`, `class1`, `_int` | `int`, `double`, `class`, `public`, `package`, `for` |

### About keywords

- **Reserved keywords** (`int`, `double`, `class`, `public`, `package`, `for`, …) have special meaning in Java, so they can't be variable names. IntelliJ shows them in **orange**.
- Java is **case-sensitive**. Only the exact lowercase keyword is blocked:
  - `int` ❌ but `INT`, `Int`, `iNt` ✅
  - `public` ❌ but `Public` ✅
- To use a keyword-like name, change one letter's case or add a digit or underscore: `class1`, `_int`, `if1`.
- No need to memorize every keyword. IntelliJ will flag them.

### Practice exercise (similar to the one done in class)

Find the invalid names:

| Name | Valid? | Reason |
|---|---|---|
| `geekyraghav` | ✅ | Only letters |
| `_basic` | ✅ | Can start with `_` |
| `raghav-garg` | ❌ | `-` is a special character |
| `a#b` | ❌ | `#` is not allowed |
| `a@b` | ❌ | `@` is not allowed |
| `geeks for geeks` | ❌ | Contains spaces |
| `INT` | ✅ | Keyword blocking is case-sensitive |
| `int` | ❌ | Reserved keyword |
| `raghav's` | ❌ | Apostrophe `'` is not allowed |
| `420` | ❌ | Starts with a number |
| `r420` | ✅ | The number isn't first |
| `public` | ❌ | Reserved keyword |
| `Public` | ✅ | Capital P makes it different |
| `raghav,garg` | ❌ | Comma is not allowed |

### Allowed vs Good

- **Allowed:** anything that follows the rules.
- **Good:** **meaningful names**, e.g. `radius` instead of `r`, `area` instead of `a`.

---

## 11. Taking Input from the User (Scanner)

### Why?

Until now we changed values **inside the code**. Real programs (apps, games, Google's calculator) **never show code to users**. They ask "Enter your age", "Enter radius", and so on, and then show the result. Getting values while the program runs is called **taking input**.

### Steps

```java
import java.util.Scanner;   // 1. import Scanner (IntelliJ adds this automatically)

public class AreaWithInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);   // 2. create a Scanner (sc is just a name)

        System.out.print("Enter radius: ");    // prompt (print, not println)
        double r = sc.nextDouble();            // 3. read a double from the keyboard

        double area = 3.14 * r * r;
        System.out.print("Area is: ");
        System.out.println(area);
    }
}
```

Sample run:
```
Enter radius: 5
Area is: 78.5
```

### Notes

- **Import line:** `import java.util.Scanner;`. If you delete it, Scanner shows a red error.
- **Scanner line:** `Scanner sc = new Scanner(System.in);`
  - Memorize it for now. `new`, objects, and classes are covered in OOP.
  - `System.in` means input comes from the **keyboard**.
  - `sc` is the Scanner's name, just like a variable name. Keep it as `sc` to avoid confusion.
- **Reading methods** (note the capital letter):

| Variable type | Method |
|---|---|
| `int` | `sc.nextInt()` |
| `double` | `sc.nextDouble()` |

  The capital `I` and `D` come from the **camelCase** naming convention.
- When the program waits for input, **click in the output panel**, type the value, and press **Enter**.
- **Use `print` (not `println`) for prompts** so the input is typed on the same line as the message.
- `sc.close();` at the end closes the scanner. It's good practice but not required right now.
- 💡 Type the full Scanner line yourself instead of relying on autocomplete. You'll remember the syntax better for interviews.

### Example: Sum of three numbers

```java
import java.util.Scanner;

public class SumOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        System.out.print("Enter third number: ");
        int c = sc.nextInt();

        int sum = a + b + c;
        System.out.println("Sum is: " + sum);
    }
}
```

- To enter **multiple inputs**, press **Enter** after each value, or type them on one line separated by **spaces** (`1 2 5`).
- Pressing Enter is safer, and required for characters.

### Example: Simple Interest

**Formula:** SI = (P × R × T) / 100

```java
import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the principal amount: ");
        double p = sc.nextDouble();
        System.out.print("Enter the rate of interest: ");
        double r = sc.nextDouble();
        System.out.print("Enter the time (years): ");
        double t = sc.nextDouble();

        double si = p * r * t / 100;
        System.out.println("Simple Interest is: " + si);
    }
}
```

> Why all `double`? See [Section 13](#13-division-with-different-data-types). Using all `int` can give a wrong answer.

---

## 12. Modulus Operator `%`

- `%` (the percent symbol) is the **modulus operator**, the 5th arithmetic operator.
- It works the same in Java, C++, and Python.
- **`a % b` = the remainder when `a` is divided by `b`.**
- Use it with **integers**.

```java
System.out.println(37 % 6);   // 1   (6 × 6 = 36, remainder 1)
System.out.println(5 % 3);    // 2   (3 × 1 = 3, remainder 2)
System.out.println(5 % 2);    // 1

int a = 6, b = 4;
int c = a % b;
System.out.println(c);        // 2
```

Compare:

| Expression (`int`) | Result |
|---|---|
| `5 / 2` | `2` (quotient) |
| `5 % 2` | `1` (remainder) |

**Where it's used:** checking **divisibility** (for example, even or odd) in upcoming **conditional statements** (if-else).

### Properties of `%`

| # | Property | Example |
|---|---|---|
| 1 | If `a < b` (both positive), **`a % b = a`** | `5 % 37 = 5`, `2 % 4 = 2`, `2 % 8 = 2` |
| 2 | **`a % (-b) = a % b`** (a negative divisor is ignored) | `5 % -2 = 5 % 2 = 1` |
| 3 | **`(-a) % b = -(a % b)`** (the sign follows the dividend) | `-5 % 2 = -1` |

**Worked example:** `-39 % -10`
1. Property 2: `-39 % -10` = `-39 % 10`
2. Property 3: `-39 % 10` = `-(39 % 10)` = `-(9)`
3. **Answer = `-9`**

---

## 13. Division with Different Data Types

### The puzzle

```java
double x = 5 / 2;
System.out.println(x);   // 2.0 ❗ (not 2.5)
```

### Why?

1. In `a = b`, **the right side is computed first**, then stored on the left.
2. Java sees `5 / 2`. Both are `int`, so **int / int gives int** and the result is `2`.
3. That `2` goes into a `double` box, so it becomes `2.0`.

The `double` on the left **doesn't change how the right side is calculated**.

### Fix: make at least one operand a `double`

| Expression | Result |
|---|---|
| `5 / 2` | `2` |
| `5.0 / 2.0` | `2.5` |
| `5.0 / 2` | `2.5` |
| `5 / 2.0` | `2.5` |

```java
double x = 5.0 / 2;
System.out.println(x);   // 2.5 ✅
```

### Rule

> In any operation, if **even one operand is `double`**, the result is `double`.
> `int op int → int`  |  `double op int → double`  |  `double op double → double`

⚠️ Expressions are evaluated **left to right**, so an early `int / int` step can still lose decimals before a `double` appears. **Safest habit: make all operands `double`.**

### Real bug: Simple Interest with `int`s

```java
int p = 69, r = 5, t = 8;
double si = p * r * t / 100;
System.out.println(si);      // 27.0 ❌   (actual answer: 2760 / 100 = 27.6)
```

- `p * r * t / 100` is all integers, so the result is the integer `27`, which is stored as `27.0`.
- **Fix:** use `100.0`, or better, declare `p`, `r`, `t` as `double`.

```java
double si = p * r * t / 100.0;   // 27.6 ✅
```

> This is a **logical mistake**. The program runs, but the answer is wrong.
> A **syntax error** is different: the code breaks Java's grammar (e.g., a missing `;`) and won't run at all.

---

## 14. `char` Data Type, ASCII Values & Typecasting

### 14.1 `char`

- Stores a **single character**: a letter (`a`–`z`, `A`–`Z`), a digit (`0`–`9`), or a symbol (`$`, `%`, `+`, space, …).
- Written in **single quotes** `' '`.

```java
char nikita = 's';
System.out.println(nikita);   // s

char ch = '$';
System.out.println(ch);       // $

char seven = '7';             // '7' is a CHARACTER, not the number 7
System.out.println(seven);    // 7
```

- ❌ `char c = 'ab';` gives an error. Only **one** character fits in single quotes.
- **Text with multiple characters is a String** and goes in **double quotes**: `"ab"`.
- `'a'` and `'A'` are **completely different** characters.
- A common generic name for a char variable is `ch`.

### 14.2 ASCII Values

- There are **few characters** on a keyboard: 26 lowercase + 26 uppercase + 10 digits + ~20 symbols. **128 codes** cover them all.
- **Every character has an integer code** called its **ASCII value**.
- Internally, a `char` variable stores this **number**. The type just displays it as a character.

#### ⭐ Must-remember values

| Character | ASCII | Range |
|---|---|---|
| `'a'` | **97** | `'a'`–`'z'` → 97 to 122 |
| `'A'` | **65** | `'A'`–`'Z'` → 65 to 90 |
| `'0'` | **48** | `'0'`–`'9'` → 48 to 57 |

- Each next letter or digit is **+1**: `'b'` = 98, `'c'` = 99, `'B'` = 66, `'2'` = 50, `'3'` = 51.
- To get `'z'`: 97 + 25 = **122**. To get `'Z'`: 65 + 25 = **90**.
- **Lowercase − Uppercase = 32** (`'a'` − `'A'` = 97 − 65 = 32).
- Other values seen in class: **space `' '` = 32**, `'\''` (single quote) = 39, `'+'` = 43.
- Some codes, like 17, are **non-printable** characters, so nothing visible prints.
- ASCII values are the same in Java, C, C++, etc.

### 14.3 Typecasting

**Typecasting** means **converting a value from one data type to another**.

#### char → int (get the ASCII value)

```java
char ch = 'A';

int x = ch;                  // IMPLICIT typecasting (done automatically)
System.out.println(x);       // 65

int y = (int) ch;            // EXPLICIT typecasting (IntelliJ says "redundant" here)
System.out.println(y);       // 65
```

- **Implicit:** Java converts automatically. It doesn't work for every type combination.
- **Explicit:** write the target type in brackets before the value: `(targetType) value`.

#### int → char

```java
int n = 65;
char ch = (char) n;          // explicit cast REQUIRED
System.out.println(ch);      // A

char q = (char) 39;          // '
char plus = (char) 43;       // +
char space = (char) 32;      // (a space)
```

- Without `(char)`, `char ch = n;` gives an **error**. Java won't convert int → char implicitly (C++ allows it). IntelliJ offers a "cast" quick-fix.
- So we usually **write explicit casts**.

#### Trick: `ch + 0`

```java
char ch = 'b';
System.out.println(ch);       // b
System.out.println(ch + 0);   // 98   ← ASCII value!
System.out.println(ch * 1);   // 98   (also works)
```

**Why?** In **char + int**, the char is converted to its integer value, so the result is an `int`: 98 + 0 = 98. This is a smart way to typecast, and we'll use it in later questions.

#### Arithmetic on characters

```java
char ch = 'b';
System.out.println(ch + ch);  // 196   (98 + 98)

char c = 'c';
System.out.println(c * c);    // 9801  (99 × 99)

char harsh = '3';
System.out.println((int) harsh);  // 51  (ASCII of the character '3', not 3!)
```

- `+`, `-`, `*` on characters operate on their **ASCII values** and give an `int`.

---

## 15. Operator Precedence (BODMAS in Java)

Also called the **hierarchy of operators**.

### Priority

| Priority | Operators |
|---|---|
| Higher | `*`, `/`, `%` (all **equal** to each other) |
| Lower | `+`, `-` (**equal** to each other) |

```java
int x = 5 + 2 * 6;       // 2*6 = 12 first, then 5+12
System.out.println(x);   // 17

int y = 4 + 2 * 3;       // 2*3 = 6 first, then 4+6
System.out.println(y);   // 10   (NOT 18)
```

### ⭐ Equal priority → Left to Right (associativity)

A common myth from school's "DMAS" is that division comes before multiplication. **It doesn't. They have equal priority**, in maths too.

```java
int z = 4 * 2 / 3;
System.out.println(z);   // 2
```

| Path | Calculation | Result |
|---|---|---|
| ✅ Left to right (what Java does) | `4 * 2 = 8` → `8 / 3` | **2** |
| ❌ Divide first | `2 / 3 = 0` → `4 * 0` | 0 |

- In real maths both paths give 2.66…, so order doesn't matter there.
- With **integers**, order changes the answer, so Java's **left-to-right** rule decides.

### Steps to evaluate any expression

1. Do the **higher-priority** operators (`*`, `/`, `%`) first.
2. Among **equal-priority** operators, go **left to right**.
3. Then do `+` and `-`, left to right.

**Example:** `int x = 2 * 4 + 6 / 7;`
1. `*` and `/` come first. Left to right, so `2 * 4 = 8` → `8 + 6 / 7`.
2. `6 / 7 = 0` (int division) → `8 + 0`.
3. **Answer = 8**

---

## 16. Compound Assignment, Increment & Decrement Operators

### 16.1 Compound assignment (shortcuts)

| Long form | Short form |
|---|---|
| `x = x + 6;` | `x += 6;` |
| `x = x - 10;` | `x -= 10;` |
| `x = x * 4;` | `x *= 4;` |
| `x = x / 2;` | `x /= 2;` |

```java
int x = 10;
x += 6;    // 16
x *= 4;    // 64
x -= 10;   // 54
System.out.println(x);  // 54
```

> 💡 **IntelliJ tip:** Double-click a variable → right-click → **Refactor → Rename** (`Shift + F6`) renames it everywhere at once.

### 16.2 Increment `++` and Decrement `--`

To add or subtract **1**, there are several equivalent ways **when written as a standalone statement**:

| Add 1 | Subtract 1 |
|---|---|
| `x = x + 1;` | `x = x - 1;` |
| `x += 1;` | `x -= 1;` |
| `x++;` | `x--;` |
| `++x;` | `--x;` |

```java
int x = 10;
x++;                     // standalone → same as x = x + 1
System.out.println(x);   // 11
```

### ⭐ Pre vs Post: the difference appears inside an expression

| Form | Name | Meaning |
|---|---|---|
| `x++` | **Post-increment** | **Use** the current value **first**, **then increment** |
| `++x` | **Pre-increment** | **Increment first**, **then use** the new value |
| `x--` | **Post-decrement** | Use first, then decrease by 1 |
| `--x` | **Pre-decrement** | Decrease by 1 first, then use |

> Memory trick: look at the order. In `x++`, x comes first, so it's used first. In `++x`, `++` comes first, so the increment happens first.

#### Example 1: Post-increment while printing

```java
int x = 10;
System.out.println(x++);   // 10  → prints the current value, then x becomes 11
System.out.println(x);     // 11
```

#### Example 2: Pre-increment while printing

```java
int x = 10;
System.out.println(++x);   // 11  → x becomes 11 first, then prints
System.out.println(x);     // 11
```

#### Example 3: Assigning to another variable ("use" isn't only printing)

```java
int x = 10;
int y = x++;               // y gets 10 (used first), THEN x becomes 11
System.out.println(x + " " + y);   // 11 10
```

```java
int x = 10;
int y = ++x;               // x becomes 11 first, THEN y gets 11
System.out.println(x + " " + y);   // 11 11
```

#### Decrement works the same way

```java
int x = 10;
System.out.println(--x);   // 9   (decrease first, then print)

int a = 10;
System.out.println(a--);   // 10  (print first, then a becomes 9)
System.out.println(a);     // 9
```

- **Use case:** these save a line in many questions (especially loops). Anything they do can also be written without them.
- ⚠️ These are **common exam and interview trick questions**. Trace the code line by line on paper.

---

## 17. True / False Statements

| Statement | Answer | Explanation |
|---|---|---|
| Each new Java instruction **has to be** written on a separate line. | **False** | Several statements can go on one line (each still ends with `;`). It **works** but looks bad, so keep one per line. Removing `;` gives an error. |
| Usually, all Java statements are entered in lowercase letters. | **True** | Keywords and most code are lowercase. Variable names can have capitals. |
| Blank spaces may be inserted between two words in a Java statement. | **True** | `int    x   =   5;` still works, but use a single space for clean code. |

---

## 18. Relational Operators & `boolean` Data Type

### 18.1 Relational operators

- **Arithmetic operators** so far: `+ - * / %`.
- **Relational operators** are used to **compare two quantities**.
- The result is always **`true` or `false`**.

| Operator | Meaning | Example | Result |
|---|---|---|---|
| `>` | Greater than | `5 > 3` | `true` |
| `<` | Less than | `5 < 3` | `false` |
| `>=` | Greater than or equal to | `8 >= 9` | `false` |
| `<=` | Less than or equal to | `8 <= 9` | `true` |
| `==` | Equal to (**equality operator**) | `6 == 6` | `true` |
| `!=` | Not equal to | `6 * 7 != 42` | `false` |

```java
System.out.println(5 > 3);         // true
System.out.println(5 < 3);         // false
System.out.println(8 >= 9);        // false
System.out.println(8 <= 9);        // true   (either smaller OR equal is enough)
System.out.println(8 <= 8);        // true
System.out.println(8 == 9);        // false
System.out.println(6 == 6);        // true
System.out.println(6 + 7 == 13);   // true
System.out.println(6 * 7 == 13);   // false
System.out.println(6 * 7 == 42);   // true
System.out.println(6 * 7 != 42);   // false
```

- In Java these print **`true` / `false`**. (C++ prints `1` / `0`.)
- ⚠️ **`=` vs `==`:**
  - `a = b` **assigns** the value of b to a.
  - `a == b` **checks** whether a and b are equal and gives true/false.
- `6 += 7` is an **error**, because you can't assign to a literal number.

### 18.2 `boolean` data type

- Stores **only two values: `true` or `false`**, or the result of a **condition**, since a condition is always true or false.
- Common generic variable name: **`flag`**.

```java
boolean flag = true;
boolean x = 5 > 3;
System.out.println(x);    // true
```

- ❌ `boolean b = 1;` / `boolean b = 0;` are **not allowed in Java** (C++ allows them).
- ❌ Typecasting `(boolean) 1` gives an error: **inconvertible types**. int and boolean can't be converted either way in Java.
- The type is spelled **`boolean`**, not `bool` (that's C++).

> **Next lecture:** if-else (conditional statements) using these relational operators and booleans.

---

## 19. Homework Summary

1. **Google:** How many digits after the decimal point can a `double` store? (What is its precision?)
2. **Volume of a sphere:** V = (4/3) × π × r³. Create variable `r`, compute the volume, and print it.
   > ⚠️ Careful: in Java `4 / 3` is **1** (integer division). Write `4.0 / 3` so the answer is correct. See [Section 13](#13-division-with-different-data-types).
3. **Total surface area of a cuboid:** TSA = 2 × (l×b + b×h + l×h). Use three `double` variables `l`, `b`, `h`.
   ```java
   double tsa = 2 * (l * b + b * h + l * h);
   ```
4. **Square of a number:** take an `int` as input and print its square.
   ```
   Enter value: 5
   Square is: 25
   ```
5. **Sum of 3 numbers:** make the program user-friendly with prompts like "Enter first number:".
6. **Simple Interest:** take principal, rate, and time as input, then print SI = P×R×T/100 with proper prompts.
7. **Google:** What is the full form of **ASCII**?
   <details><summary>Answer</summary>American Standard Code for Information Interchange</details>
8. **Practice:** try `--x` and `x--` in print statements and assignments yourself.

> Do homework honestly, on your own, in IntelliJ. Create a new file, write `psvm`, declare variables, and so on. Small mistakes (a missing `;`, forgetting `double`) are how you build the habit.

---

## 20. Quick Revision Cheat Sheet

```java
import java.util.Scanner;

public class CheatSheet {
    public static void main(String[] args) {
        // ---------- Output ----------
        System.out.print("no newline");
        System.out.println("with newline");
        System.out.print("line1\nline2\n");       // \n = new line

        // ---------- Variables & types ----------
        int a = 10;                 // integer
        double d = 3.14;            // decimal (prefer over float)
        char ch = 'A';              // single char, single quotes
        boolean flag = 5 > 3;       // true / false
        a = 20;                     // reassign (don't redeclare)

        // ---------- Arithmetic ----------
        System.out.println(7 / 2);      // 3     int / int → int (truncated)
        System.out.println(7.0 / 2);    // 3.5   any double → double
        System.out.println(7 % 2);      // 1     remainder
        System.out.println(-39 % 10);   // -9    sign follows the left operand

        // ---------- Precedence ----------
        System.out.println(4 + 2 * 3);  // 10    * before +
        System.out.println(4 * 2 / 3);  // 2     equal priority → left to right

        // ---------- ASCII & typecasting ----------
        System.out.println(ch + 0);         // 65
        System.out.println((int) 'a');      // 97
        System.out.println((char) 48);      // 0
        // 'a'=97, 'A'=65, '0'=48, ' '=32, difference a−A = 32

        // ---------- Increment ----------
        int x = 10;
        int y = x++;                    // y=10, x=11 (use, then increment)
        int z = ++x;                    // x=12, z=12 (increment, then use)
        x += 5;                         // x = x + 5

        // ---------- Relational ----------
        System.out.println(6 * 7 == 42);    // true
        System.out.println(8 != 8);         // false

        // ---------- Input ----------
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();               // sc.nextDouble() for double
        System.out.println("You entered: " + n);
        sc.close();
    }
}
```
