# Pattern Printing in Java (Nested Loops)

> Cleaned-up notes from the lecture transcript. Class chatter and promo talk have been removed.
> The raw transcript is saved in `transcript.txt`.

---

## Table of Contents

1. [The Big Idea](#1-the-big-idea)
2. [Pattern Index (with video timestamps)](#2-pattern-index-with-video-timestamps)
3. [Stage 1: Rectangles & Squares](#3-stage-1-rectangles--squares)
4. [Stage 2: Triangles](#4-stage-2-triangles)
5. [Stage 3: Horizontally Flipped Triangles](#5-stage-3-horizontally-flipped-triangles)
6. [Stage 4: Special Patterns (if-else inside a shape)](#6-stage-4-special-patterns-if-else-inside-a-shape)
7. [Stage 5: Two Loops Inside One Loop (spaces + stars)](#7-stage-5-two-loops-inside-one-loop-spaces--stars)
8. [Pyramid & the `nsp` / `nst` Method](#8-pyramid--the-nsp--nst-method)
9. [Diamond](#9-diamond)
10. [Bridge: Three Loops Inside One Loop](#10-bridge-three-loops-inside-one-loop)
11. [Number Spiral & Fake Values](#11-number-spiral--fake-values)
12. [How to Solve Any New Pattern](#12-how-to-solve-any-new-pattern)
13. [Common Mistakes](#13-common-mistakes)
14. [Homework (with hints)](#14-homework-with-hints)
15. [Homework Solutions](#15-homework-solutions)
16. [Quick Revision Cheat Sheet](#16-quick-revision-cheat-sheet)

---

## 1. The Big Idea

### The question is never "print exactly this"

If the question shows 3 rows of 5 stars, this is **not** an answer:

```java
System.out.println("* * * * *");
System.out.println("* * * * *");
System.out.println("* * * * *");
```

You take the size as **input**, and the pattern must come out right for **any** size.

### Nested loops

A **nested loop** is a loop inside a loop, just like nested if-else.

```java
for (int i = 1; i <= rows; i++) {           // OUTER: how many lines?
    for (int j = 1; j <= cols; j++) {       // INNER: how much to print in each line?
        System.out.print("* ");             // print, NOT println
    }
    System.out.println();                   // line finished → press Enter
}
```

| Part | Job |
|---|---|
| Outer loop (`i`) | Decides the **number of lines**. `i` = current **row number** |
| Inner loop (`j`) | Decides **how many things are printed in that line**. `j` = current **column number** |
| `print("* ")` | Stays on the same line. The space is only for looks |
| `println()` | Prints nothing, just moves to the next line |

- The inner loop runs **completely** for every single value of `i`, and `j` **starts again from 1** each time.
- Use a **different variable** for the inner loop. By convention: `i` outside, `j` inside.
- A `while` loop would also work; `for` is just the convention here.

### ⭐ Structure vs Content

Every pattern is two separate questions:

1. **Structure (shape):** decided by the **loop limits**.
2. **Content (what is printed):** decided by the **print statement**.

Change the limits and the shape changes. Change the print and the content changes. The teacher calls this **modular** code: set up the skeleton once, then reuse it with tiny edits.

### Full program template

All later snippets show only the pattern part and assume `n` has already been taken as input. To run one, paste it where the comment is:

```java
package Pattern_Printing;

import java.util.Scanner;

public class PatternName {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n = sc.nextInt();

        // pattern code goes here
    }
}
```

> 💡 Make a **separate file for each pattern** (StarSquare, NumberSquare, AlphabetSquare, ...).

---

## 2. Pattern Index (with video timestamps)

| # | Pattern | Key idea | Video |
|---|---|---|---|
| Q1 | [Rectangle](#q1-star-rectangle) | `i: 1→rows`, `j: 1→cols` | 1:17 |
| Q2 | [Square](#q2-star-square) | `j: 1→n` | 20:39 |
| Q3 | [Number square](#q3-number-square) | print `j` | 24:11 |
| Q4 | [Alphabet square](#q4-alphabet-square) | print `(char)(j + 64)` | 29:59 |
| Q5 | [Number square 2](#q5-number-square-2) | print `i` | 39:12 |
| Q6 | [Triangle](#q6-star-triangle) | `j: 1→i` | 43:02 |
| Q7 | [Number triangle](#q7-number-triangle) | triangle, print `j` | 56:43 |
| Q8 | [Flipped triangle](#q8-horizontally-flipped-triangle) | `j: 1→n+1-i` | 1:03:04 |
| Q9 | [Hollow rectangle](#q9-hollow-rectangle) | if on the boundary | 1:20:32 |
| Q10 | [Star plus](#q10-star-plus) | if middle row or column | 1:27:29 |
| Q11 | [Floyd's triangle](#q11-floyds-triangle) | extra variable | 1:33:42 |
| Q12 | [Binary triangle](#q12-binary-triangle) | `(i + j)` even or odd | 1:38:38 |
| Q13 | [Odd number triangle](#q13-odd-number-triangle) | print `2*j - 1` | 1:58:34 |
| Q14 | [Vertically flipped triangle](#q14-vertically-flipped-triangle) | spaces loop + stars loop | 2:05:53 |
| Q15 | [Vertically flipped number triangle](#q15-vertically-flipped-number-triangle) | same, print `j` | 2:31:20 |
| Q16 | [Rhombus](#q16-rhombus) | spaces triangle + star square | 2:35:22 |
| Q17 | [Pyramid](#8-pyramid--the-nsp--nst-method) | `2*i - 1` stars, or `nsp`/`nst` | 2:42:05 |
| Q18 | [Diamond](#9-diamond) | pyramid + upside-down pyramid | 3:00:02 |
| Q19 | [Bridge](#10-bridge-three-loops-inside-one-loop) | three inner loops | 3:13:41 |
| Q20 | [Spiral](#11-number-spiral--fake-values) | `min(i, j)` + fake values | 3:25:43 |

---

## 3. Stage 1: Rectangles & Squares

### Q1: Star Rectangle

Building it step by step:

1. Start with one `println("* * * * *")` per row.
2. The same line is repeated, so put it in a loop. Now the number of **rows** is variable.
3. Inside the line, the star is also repeated, so put it in a second loop. Now the number of **columns** is variable too.

```java
for (int i = 1; i <= rows; i++) {
    for (int j = 1; j <= cols; j++) {
        System.out.print("* ");
    }
    System.out.println();
}
```

Output (`rows = 3, cols = 5`):

```
* * * * *
* * * * *
* * * * *
```

#### Dry run (`rows = 3`, `cols = 4`)

| `i` | `i <= 3`? | `j` takes values | Printed in this line | Then |
|---|---|---|---|---|
| 1 | true | 1, 2, 3, 4 (stops at 5) | `* * * *` | `println()` |
| 2 | true | **starts again:** 1, 2, 3, 4 | `* * * *` | `println()` |
| 3 | true | 1, 2, 3, 4 | `* * * *` | `println()` |
| 4 | **false** | loop ends | | |

> Practise this on paper: write the code, draw a box for each variable, and run it line by line.

#### Can we just multiply a string by a number?

```java
System.out.println("* " * 5);   // ❌ compile error: bad operand types for '*'
```

No. `+` joins strings, but `*` doesn't work on them in Java. We need the loop.

### Q2: Star Square

A square is a rectangle where **rows = columns**, so one input `n` is enough.

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n; j++) {
        System.out.print("* ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
* * * *
* * * *
* * * *
* * * *
```

⭐ This is a **standard template**. The next few patterns change only the print statement.

### Q3: Number Square

`j` already goes 1, 2, 3, ..., n in every line, so just **print `j`**.

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n; j++) {
        System.out.print(j + " ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
1 2 3 4
1 2 3 4
1 2 3 4
1 2 3 4
```

**Another way to see it:** the inner loop alone is the old question "print 1 to n". The outer loop repeats it `n` times.

### Q4: Alphabet Square

Use ASCII values and typecasting. `'A'` is 65, so the number we need is always `j + 64`:

| `j` | `j + 64` | `(char)(j + 64)` |
|---|---|---|
| 1 | 65 | `A` |
| 2 | 66 | `B` |
| 3 | 67 | `C` |

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n; j++) {
        System.out.print((char) (j + 64) + " ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
A B C D
A B C D
A B C D
A B C D
```

- For **small letters**, use `j + 96`, because `'a'` is 97.
- Assume `n <= 26`, since there are only 26 letters.
- Starting the loop itself at 65 also works, but `j + 64` keeps the standard loop unchanged, which is more modular.

### Q5: Number Square 2

Now each line repeats its **row number**. Inside one line `i` does not change, so **print `i`**.

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n; j++) {
        System.out.print(i + " ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
1 1 1 1
2 2 2 2
3 3 3 3
4 4 4 4
```

### ⭐ Print `j` or print `i`?

| Print | You get | Because |
|---|---|---|
| `j` | `1 2 3 4` in every line | `j` changes **within** a line |
| `i` | `1 1 1 1`, then `2 2 2 2`, ... | `i` is fixed within a line |

---

## 4. Stage 2: Triangles

### Q6: Star Triangle

| Row `i` | Stars |
|---|---|
| 1 | 1 |
| 2 | 2 |
| 3 | 3 |
| 4 | 4 |

- Still `n` lines, so the **outer loop doesn't change**.
- Row `i` has `i` stars, so the inner loop runs from 1 to **`i`** instead of 1 to `n`.
- In a square the inner loop didn't depend on `i`. **Here it does.**

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= i; j++) {      // only change: n → i
        System.out.print("* ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
*
* *
* * *
* * * *
```

### Q7: Number Triangle

Same triangle structure, print `j` instead of a star.

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= i; j++) {
        System.out.print(j + " ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
1
1 2
1 2 3
1 2 3 4
```

For the alphabet version (`A`, `A B`, `A B C`, ...), print `(char) (j + 64)`.

---

## 5. Stage 3: Horizontally Flipped Triangles

### Q8: Horizontally Flipped Triangle

```
* * * *
* * *
* *
*
```

> 💡 The **outer loop almost never changes**. The number of lines is still `n`. Only work out what happens inside each line.

#### Method 1: Find the formula

| Row `i` | Largest `j` | `i` + largest `j` |
|---|---|---|
| 1 | 4 | 5 |
| 2 | 3 | 5 |
| 3 | 2 | 5 |
| 4 | 1 | 5 |

The sum is always `n + 1`. So `i + jMax = n + 1`, which gives **`jMax = n + 1 - i`**.

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n + 1 - i; j++) {
        System.out.print("* ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
* * * *
* * *
* *
*
```

#### Method 2: Extra variable (no formula)

If you can't find the formula, just describe what you see: *the first line has `n` stars, and each next line has one less*.

```java
int a = n;                              // stars to print in the current line
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= a; j++) {
        System.out.print("* ");
    }
    a--;                                // next line needs one star less
    System.out.println();
}
```

Output (`n = 4`):

```
* * * *
* * *
* *
*
```

⚠️ `a--` goes **after the inner loop but inside the outer loop**, because it should happen once per line.

#### Flipped number triangle

Keep Method 1 and print `j`:

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n + 1 - i; j++) {
        System.out.print(j + " ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
1 2 3 4
1 2 3
1 2
1
```

#### A student's alternative: run `j` backwards

```java
for (int i = 1; i <= n; i++) {
    for (int j = n; j >= i; j--) {
        System.out.print(j + " ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
4 3 2 1
4 3 2
4 3
4
```

- With stars this gives the same flipped triangle, because the loop runs the same number of times.
- With **numbers** it's a different pattern, so `j: 1 → n + 1 - i` is the better standard template.
- ⚠️ With `j--`, the condition must be `>=`. The wrong sign can give an **infinite loop**, which happened in class.

---

## 6. Stage 4: Special Patterns (if-else inside a shape)

The structure is still a rectangle, square or triangle. Now an **if-else** (or an extra variable) decides what to print in each cell.

### Q9: Hollow Rectangle

The empty middle isn't "nothing". A **space is also a character** that gets printed. If that's hard to picture, imagine `#` in the middle first, then replace `#` with a space.

A star is printed only on the **boundary**:

| Boundary | Condition |
|---|---|
| First row | `i == 1` |
| Last row | `i == rows` |
| First column | `j == 1` |
| Last column | `j == cols` |

Any **one** of these is enough, so join them with `||` (or).

```java
for (int i = 1; i <= rows; i++) {
    for (int j = 1; j <= cols; j++) {
        if (i == 1 || i == rows || j == 1 || j == cols) {
            System.out.print("* ");
        } else {
            System.out.print("  ");     // TWO spaces
        }
    }
    System.out.println();
}
```

Output (`rows = 4, cols = 7`):

```
* * * * * * *
*           *
*           *
* * * * * * *
```

⭐ **Why two spaces?** `"* "` is 2 characters wide (star + gap), so an empty cell must also be 2 wide. With only one space the shape gets distorted.

### Q10: Star Plus

See it as a **square** where most cells are spaces. Print a star when the row is the middle row **or** the column is the middle column.

- `n` must be **odd**, otherwise there is no exact middle.
- `mid = n / 2 + 1`. For `n = 5` that is 2 + 1 = 3. `(n + 1) / 2` also works.

```java
int mid = n / 2 + 1;
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n; j++) {
        if (i == mid || j == mid) {
            System.out.print("* ");
        } else {
            System.out.print("  ");
        }
    }
    System.out.println();
}
```

Output (`n = 5`):

```
    *
    *
* * * * *
    *
    *
```

### Q11: Floyd's Triangle

The shape is a normal triangle, but the numbers **keep continuing** across lines. They aren't simply `i` or `j`.

> 💡 When the printed value has no easy relation with `i` and `j`, use an **extra variable**.

```java
int a = 1;                              // outside BOTH loops
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= i; j++) {
        System.out.print(a + " ");
        a++;                            // after printing, get ready for the next number
    }
    System.out.println();
}
```

Output (`n = 4`):

```
1
2 3
4 5 6
7 8 9 10
```

`System.out.print(a++ + " ")` does the same in one line (print first, then increment), but keeping `a++` separate is easier to read.

### Q12: Binary Triangle

```
1
0 1
1 0 1
0 1 0 1
```

#### Method 1: Look at `i + j`

`i == j` explains the 1s on the diagonal, but not the others. So check the **sum**:

| Cell (`i`, `j`) | `i + j` | Printed |
|---|---|---|
| (1, 1) | 2, even | 1 |
| (3, 1) | 4, even | 1 |
| (4, 2) | 6, even | 1 |
| (2, 1) | 3, odd | 0 |
| (3, 2) | 5, odd | 0 |
| (4, 3) | 7, odd | 0 |

**Even sum → 1, odd sum → 0.** The diagonal is covered too: when `i == j`, the sum is `2i`, which is always even.

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= i; j++) {
        if ((i + j) % 2 == 0) {
            System.out.print("1 ");
        } else {
            System.out.print("0 ");
        }
    }
    System.out.println();
}
```

Output (`n = 5`):

```
1
0 1
1 0 1
0 1 0 1
1 0 1 0 1
```

⚠️ **Major mistake:** writing `i + j % 2`. `%` has higher priority than `+`, so Java computes `i + (j % 2)`. Always write **`(i + j) % 2`**.

#### Method 2: How you'd reach this yourself

Observe that odd rows start with 1, even rows start with 0, and then values alternate. That gives four cases:

| `i` | `j` | Print | Sum |
|---|---|---|---|
| odd | odd | 1 | even |
| odd | even | 0 | odd |
| even | odd | 0 | odd |
| even | even | 1 | even |

Four `if` conditions work. Then notice that odd + odd and even + even are both **even**, so they combine into the single `(i + j) % 2` check. It's normal not to see the short version at first.

### Q13: Odd Number Triangle

Row `i` prints the **first `i` odd numbers**.

#### Method 1: Formula

The `j`-th odd number is **`2*j - 1`** (1, 3, 5, 7, ...). So replace `j` with `2*j - 1` in the number triangle.

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= i; j++) {
        System.out.print((2 * j - 1) + " ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
1
1 3
1 3 5
1 3 5 7
```

#### Method 2: Extra variable

Every line starts from 1 and goes up by 2.

```java
for (int i = 1; i <= n; i++) {
    int a = 1;                          // inside outer loop → resets every line
    for (int j = 1; j <= i; j++) {
        System.out.print(a + " ");
        a += 2;
    }
    System.out.println();
}
```

Output (`n = 4`):

```
1
1 3
1 3 5
1 3 5 7
```

### ⭐ Where should the extra variable go?

| Position | Effect | Example |
|---|---|---|
| Outside **both** loops | Continues across lines | Floyd's triangle |
| Inside outer, before inner | **Resets** on every line | Odd number triangle |

If you put `int a = 1` outside both loops in Q13, you get `1`, `3 5`, `7 9 11`, ... which is Floyd's triangle with odd numbers.

---

## 7. Stage 5: Two Loops Inside One Loop (spaces + stars)

### Q14: Vertically Flipped Triangle

```
      *
    * *
  * * *
* * * *
```

The blank area on the left is **not dead space**. Spaces are being printed there.

**Naming:** mirror the normal triangle upside down and you get the *horizontally* flipped one (Q8). Mirror it left-to-right and you get this *vertically* flipped one.

#### Method 1: Treat it as a square

| Cell | `i + j` (`n = 4`) | Printed |
|---|---|---|
| (1, 4), (2, 3), (3, 2), (4, 1) | 5 | star |
| (2, 4), (3, 3), (4, 4), ... | more than 5 | star |
| (1, 1), (1, 3), (2, 2), ... | 4 or less | space |

So a star is printed when **`i + j > n`**.

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n; j++) {
        if (i + j > n) {
            System.out.print("* ");
        } else {
            System.out.print("  ");
        }
    }
    System.out.println();
}
```

Output (`n = 4`):

```
      *
    * *
  * * *
* * * *
```

**Limitation:** if you print `j` here, you get `4`, `3 4`, `2 3 4`, ... and not `1`, `1 2`, `1 2 3`. Also, such a condition isn't always easy to spot.

#### ⭐ Method 2: Break it into pieces

Look at each line separately:

| Line `i` | Spaces | Stars |
|---|---|---|
| 1 | 3 | 1 |
| 2 | 2 | 2 |
| 3 | 1 | 3 |
| 4 | 0 | 4 |
| **`i`** | **`n - i`** | **`i`** |

Every line prints *some spaces, then some stars*. So **two loops run inside every line**. The figure splits into two shapes we already know (dots mark the spaces):

```
. . .        *
. .      +   * *
.            * * *
             * * * *
```

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n - i; j++) {      // loop 1: spaces
        System.out.print("  ");
    }
    for (int j = 1; j <= i; j++) {          // loop 2: stars
        System.out.print("* ");
    }
    System.out.println();                   // only after BOTH loops
}
```

Output (`n = 4`):

```
      *
    * *
  * * *
* * * *
```

**Points to remember**

- The order is **left to right**: spaces are on the left, so their loop comes first.
- The spaces limit is `n - i`, **not** `n + 1 - i`, because the last line has 0 spaces.
- This is **two loops inside one loop**, not three nested loops. The two inner loops sit side by side at the same level.
- Both inner loops can use `j`, because the first `j` is gone before the second loop starts. You can use `j` and `k` to be clearer. An **outer and inner** loop must have different variables.
- No spaces are needed after the stars, because nothing visible follows them.

> 💡 **Debugging trick:** print `#` instead of spaces to see exactly how many are printed. You can also comment out one of the two loops and look at each piece alone.

### Q15: Vertically Flipped Number Triangle

Method 2 is modular, so just print `j` in the second loop.

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n - i; j++) {
        System.out.print("  ");
    }
    for (int j = 1; j <= i; j++) {
        System.out.print(j + " ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
      1
    1 2
  1 2 3
1 2 3 4
```

This is where Method 2 wins: with Method 1, `j` counts the space cells too, so the numbers come out wrong.

### Q16: Rhombus

Don't look at it as a slanted shape. Read it **line by line**:

| Line `i` | Spaces | Stars |
|---|---|---|
| 1 | 3 | 4 |
| 2 | 2 | 4 |
| 3 | 1 | 4 |
| 4 | 0 | 4 |

That is a **spaces triangle + star square**. Take Q14 and change just one limit: stars go up to `n` instead of `i`.

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n - i; j++) {
        System.out.print("  ");
    }
    for (int j = 1; j <= n; j++) {          // only change from Q14: i → n
        System.out.print("* ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
      * * * *
    * * * *
  * * * *
* * * *
```

---

## 8. Pyramid & the `nsp` / `nst` Method

### Q17: Pyramid

| Line `i` | Spaces | Stars |
|---|---|---|
| 1 | 3 | 1 |
| 2 | 2 | 3 |
| 3 | 1 | 5 |
| 4 | 0 | 7 |
| **`i`** | **`n - i`** | **`2*i - 1`** |

Stars go 1, 3, 5, 7: the `i`-th odd number is `2*i - 1`.

### Method 1: Formula

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n - i; j++) {
        System.out.print("  ");
    }
    for (int j = 1; j <= 2 * i - 1; j++) {
        System.out.print("* ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
      *
    * * *
  * * * * *
* * * * * * *
```

⚠️ In Q13, `2*j - 1` was the **value being printed**. Here `2*i - 1` is the **loop limit**, so it changes the structure.

### ⭐ Method 2: `nsp` and `nst` (no formula)

- `nsp` = **n**umber of **sp**aces in the current line
- `nst` = **n**umber of **st**ars in the current line

Only answer two simple questions:

1. **What does the first line have?** `n - 1` spaces and 1 star.
2. **What changes from one line to the next?** Spaces go down by 1, stars go up by 2.

```java
int nsp = n - 1;                        // first line: spaces
int nst = 1;                            // first line: stars
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= nsp; j++) {
        System.out.print("  ");
    }
    for (int j = 1; j <= nst; j++) {
        System.out.print("* ");
    }
    nsp--;                              // get ready for the next line
    nst += 2;
    System.out.println();
}
```

Output (`n = 4`):

```
      *
    * * *
  * * * * *
* * * * * * *
```

Dry run (`n = 4`):

| `i` | `nsp` | `nst` |
|---|---|---|
| 1 | 3 | 1 |
| 2 | 2 | 3 |
| 3 | 1 | 5 |
| 4 | 0 | 7 |

- Change `nst += 2` to `nst++` and you get the **vertically flipped triangle** (Q14).
- The teacher recommends this method because it works for almost any "spaces and stars" pattern without maths. If the formula is obvious, Method 1 is fine too.

### The "accidental" pyramid

If you print **one** space instead of two in the spaces loop of Q14, the rows shift and it looks like a pyramid:

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n - i; j++) {
        System.out.print(" ");              // single space
    }
    for (int j = 1; j <= i; j++) {
        System.out.print("* ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
   *
  * *
 * * *
* * * *
```

It's a nice trick, but it's a different pattern: rows have 1, 2, 3, 4 stars, not 1, 3, 5, 7.

---

## 9. Diamond

### Q18: Diamond

For input `n`, the diamond has `n` lines in the upper half and `n - 1` in the lower half, so **`2n - 1` lines in total**.

> The input is `n = 4`, not 7. `n` is how far the diamond spreads from its centre.

**Idea:** output is printed top to bottom, so write one pattern's code, then the next pattern's code **below** it.

| | Upper part (pyramid) | Lower part (upside-down pyramid) |
|---|---|---|
| Lines | `n` (includes the middle line) | `n - 1` |
| `nsp` starts at | `n - 1` | `1` |
| `nst` starts at | `1` | `2*n - 3` |
| After each line | `nsp--`, `nst += 2` | `nsp++`, `nst -= 2` |

**Why `2n - 3`?** The middle line has `2n - 1` stars. The next line has 2 fewer: `2n - 1 - 2 = 2n - 3`.

```java
// ---------- upper part: pyramid ----------
int nsp = n - 1;
int nst = 1;
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= nsp; j++) {
        System.out.print("  ");
    }
    for (int j = 1; j <= nst; j++) {
        System.out.print("* ");
    }
    nsp--;
    nst += 2;
    System.out.println();
}

// ---------- lower part: upside-down pyramid ----------
nsp = 1;                                // no 'int' again, just reassign
nst = 2 * n - 3;
for (int i = 1; i <= n - 1; i++) {      // one line less
    for (int j = 1; j <= nsp; j++) {
        System.out.print("  ");
    }
    for (int j = 1; j <= nst; j++) {
        System.out.print("* ");
    }
    nsp++;
    nst -= 2;
    System.out.println();
}
```

Output (`n = 4`):

```
      *
    * * *
  * * * * *
* * * * * * *
  * * * * *
    * * *
      *
```

**Why does `nst -= 4` also work?** After the upper loop ends, `nst` has already been increased once more, to `2n + 1`. Subtracting 4 gives `2n - 3`. Setting `nst = 2*n - 3` directly is clearer.

---

## 10. Bridge: Three Loops Inside One Loop

### Q19: Bridge

```
* * * * * * * * *
* * * *   * * * *
* * *       * * *
* *           * *
*               *
```

**Step 1: Set the top line aside.** It doesn't fit the rest of the pattern, so print it separately with one simple loop. It has `2*n - 1` stars (9 for `n = 5`).

**Step 2: Break the remaining `n - 1` lines into three pieces.**

| Line `i` (`n = 5`) | Stars | Spaces | Stars |
|---|---|---|---|
| 1 | 4 | 1 | 4 |
| 2 | 3 | 3 | 3 |
| 3 | 2 | 5 | 2 |
| 4 | 1 | 7 | 1 |
| **`i`** | **`n - i`** | **`2*i - 1`** | **`n - i`** |

- The left and right pieces look like mirror images, but line by line they print the **same number of stars**. So the first and third loops are **identical**.
- The spaces start at 1 and go up by 2, so `nsp` works well here.

```java
// top line
for (int i = 1; i <= 2 * n - 1; i++) {
    System.out.print("* ");
}
System.out.println();

// remaining n - 1 lines
int nsp = 1;
for (int i = 1; i <= n - 1; i++) {
    for (int j = 1; j <= n - i; j++) {      // left stars
        System.out.print("* ");
    }
    for (int j = 1; j <= nsp; j++) {        // middle spaces
        System.out.print("  ");
    }
    for (int j = 1; j <= n - i; j++) {      // right stars (same as left)
        System.out.print("* ");
    }
    nsp += 2;
    System.out.println();
}
```

Output (`n = 5`):

```
* * * * * * * * *
* * * *   * * * *
* * *       * * *
* *           * *
*               *
```

**Where does `n - i` come from?** The lower part is a flipped triangle of size `n - 1`. Put `n - 1` in place of `n` in `n + 1 - i`: `(n - 1) + 1 - i = n - i`.

You could skip `nsp` and use `2*i - 1` for the spaces directly.

---

## 11. Number Spiral & Fake Values

### Q20: Spiral

The hardest pattern of the lecture. For `n = 4` the target is:

```
1 1 1 1 1 1 1
1 2 2 2 2 2 1
1 2 3 3 3 2 1
1 2 3 4 3 2 1
1 2 3 3 3 2 1
1 2 2 2 2 2 1
1 1 1 1 1 1 1
```

When a pattern is scary, **solve one part first and then extend it**.

### Step 1: Only the top-left `n × n` part

It's a square, so write down row and column numbers for a few cells:

| Cell (`i`, `j`) | Printed |
|---|---|
| (3, 2) | 2 |
| (2, 5) | 2 |
| (5, 4) | 4 |
| (5, 5) | 5 |

Every cell holds the **smaller of `i` and `j`**.

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n; j++) {
        System.out.print(Math.min(i, j) + " ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
1 1 1 1
1 2 2 2
1 2 3 3
1 2 3 4
```

`Math.min(a, b)` is a built-in method that returns the smaller number (capital `M` in `Math`). It works the same as if-else or a ternary:

```java
System.out.print((i < j ? i : j) + " ");    // keep the brackets around the ternary
```

> 💡 If nothing obvious relates to `i` and `j`, try their **sum, difference, product, minimum, or maximum**.

### Step 2: The full pattern using fake values

The full figure is a square of size **`2n - 1`** (7 for `n = 4`), and it is **symmetric** both left-right and top-bottom:

- Column 5 looks like column 3, column 6 like column 2, column 7 like column 1.
- The same is true for rows.

So when a row or column number goes past `n`, **pretend** it's the matching smaller one:

| Real value | Fake value | Sum |
|---|---|---|
| 5 | 3 | 8 |
| 6 | 2 | 8 |
| 7 | 1 | 8 |

The sum is always `2n`, so **fake = `2*n` − real**.

Check one cell: (5, 6) becomes (3, 2), and min(3, 2) = 2, which matches the figure.

```java
for (int i = 1; i <= 2 * n - 1; i++) {
    for (int j = 1; j <= 2 * n - 1; j++) {
        int a = i;                          // copies of i and j
        int b = j;
        if (a > n) a = 2 * n - a;           // fake row
        if (b > n) b = 2 * n - b;           // fake column
        System.out.print(Math.min(a, b) + " ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
1 1 1 1 1 1 1
1 2 2 2 2 2 1
1 2 3 3 3 2 1
1 2 3 4 3 2 1
1 2 3 3 3 2 1
1 2 2 2 2 2 1
1 1 1 1 1 1 1
```

⚠️ **Never change `i` or `j` themselves** inside the loop. They control the loops, so changing them breaks the count (or never lets it finish). That's why we use the copies `a` and `b`.

---

## 12. How to Solve Any New Pattern

1. **Write row and column numbers** beside the figure, on paper.
2. **Count the lines.** That's your outer loop, usually `1 → n`.
3. **Go line by line.** What is printed, and how many times?
4. **Treat blanks as something.** They are spaces; imagine `#` if it helps.
5. **Pick the structure:**
   - Known shape: use its template.
   - Blanks on the left or in the middle: break the figure into pieces, with one inner loop per piece, left to right.
   - Shape inside a square: square template + if-else.
   - Top and bottom halves differ: write two separate blocks, one below the other.
   - One odd line (like the bridge's top): print it separately.
6. **Find each loop limit** with a formula (small table of `i` vs count) or with a variable (`nsp`, `nst`, `a`): first-line value, then change per line.
7. **Pick the content:** star, `j`, `i`, a char, or an extra variable.
8. **Test** with a few values of `n`, including `n = 1`.

---

## 13. Common Mistakes

| Mistake | What happens | Fix |
|---|---|---|
| `println("* ")` in the inner loop | Every star on its own line | Use `print` |
| Missing `println()` after the inner loop | Everything on one line | Add it inside the outer loop |
| Same variable in outer and inner loop | Compile error if redeclared, wrong loops if reused | Use `i` and `j` |
| `i + j % 2` | `%` is done first, wrong result | `(i + j) % 2` |
| One space where `"* "` is used | Shape is distorted | Use two spaces |
| `n + 1 - i` for leading spaces | One extra space in every line | `n - i` |
| Even `n` for plus or cross | No exact middle | Take an odd `n` |
| Extra variable in the wrong place | Doesn't reset, or resets too often | See the table in [Q13](#-where-should-the-extra-variable-go) |
| `j--` with the wrong comparison | Possible infinite loop | `j >= limit` when counting down |
| `int nsp` declared twice (diamond) | Compile error | Reassign without `int` |
| Changing `i` or `j` inside the loop | Loop count breaks | Use copies `a` and `b` |

---

## 14. Homework (with hints)

Try each one yourself for **5 to 20 minutes** before opening the solutions, as the teacher insisted. All figures are for `n = 4` unless mentioned.

> 📝 The transcript has no pictures. For H2, H4, H7 and H9 the teacher didn't read the whole figure aloud, so those are reconstructed from the title and the discussion. Check them against the video (timestamps given).

**H1. Small case alphabet square** (35:30)
```
a b c d
a b c d
a b c d
a b c d
```
Hint: `'a'` is 97. What must you add to 1?

**H2. Alphabet square 2** (41:51)
```
A A A A
B B B B
C C C C
D D D D
```
Hint: compare Q3 with Q5.

**H3. Capital & small alphabet square** (42:16)
```
a a a a
B B B B
c c c c
D D D D
```
Hint: what is special about the row numbers with small letters?

**H4. Alphabet triangle 2** (1:01:15)
```
A
B B
C C C
D D D D
```
Hint: H2's content in Q6's structure.

**H5. Alphanumeric triangle** (1:01:40)
```
1
A B
1 2 3
A B C D
```
Hint: odd rows print numbers, even rows print letters.

**H6. Flipped alphabet triangle** (1:15:08)
```
A B C D
A B C
A B
A
```
Hint: the flipped number triangle with a typecast.

**H7. Flipped alphabet triangle 2** (1:19:42)
```
A A A A
B B B
C C
D
```
Hint: figure out the structure first, then ask whether you need `i` or `j`.

**H8. Star cross**, `n = 5`, odd `n` only (1:30:37)
```
*       *
  *   *
    *
  *   *
*       *
```
Hint: it's a square. What is true about `i` and `j` on each diagonal? Remember the sum from Q8.

**H9. Vertically flipped alphabet triangle 2** (2:34:07)
```
      A
    B B
  C C C
D D D D
```
Hint: break it into spaces + a triangle you've already done. The twist is that it is not `A`, `A B`, `A B C`.

**H10. Double flipped triangle** (2:40:24)
```
1 2 3 4
  1 2 3
    1 2
      1
```
Hint: two pieces again, but this time the spaces **increase**.

**Practice advice from the lecture:** redo all the classwork patterns too, **without looking at the code**. Loops and if-else appear in nearly every DSA question (arrays, linked lists, trees, heaps), and patterns are the best practice for them.

---

## 15. Homework Solutions

> Open only after trying.

<details>
<summary><b>H1. Small case alphabet square</b></summary>

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n; j++) {
        System.out.print((char) (j + 96) + " ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
a b c d
a b c d
a b c d
a b c d
```

</details>

<details>
<summary><b>H2. Alphabet square 2</b></summary>

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n; j++) {
        System.out.print((char) (i + 64) + " ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
A A A A
B B B B
C C C C
D D D D
```

</details>

<details>
<summary><b>H3. Capital & small alphabet square</b> (solved in the second class)</summary>

Odd rows are small (`+ 96`), even rows are capital (`+ 64`).

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n; j++) {
        if (i % 2 == 1) {
            System.out.print((char) (i + 96) + " ");
        } else {
            System.out.print((char) (i + 64) + " ");
        }
    }
    System.out.println();
}
```

Output (`n = 4`):

```
a a a a
B B B B
c c c c
D D D D
```

</details>

<details>
<summary><b>H4. Alphabet triangle 2</b></summary>

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= i; j++) {
        System.out.print((char) (i + 64) + " ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
A
B B
C C C
D D D D
```

</details>

<details>
<summary><b>H5. Alphanumeric triangle</b></summary>

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= i; j++) {
        if (i % 2 == 1) {
            System.out.print(j + " ");
        } else {
            System.out.print((char) (j + 64) + " ");
        }
    }
    System.out.println();
}
```

Output (`n = 5`):

```
1
A B
1 2 3
A B C D
1 2 3 4 5
```

⚠️ Don't combine the two branches into one ternary like `(i % 2 == 1 ? j : (char) (j + 64))`. Java converts both sides to `int`, so the letters print as numbers.

</details>

<details>
<summary><b>H6. Flipped alphabet triangle</b></summary>

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n + 1 - i; j++) {
        System.out.print((char) (j + 64) + " ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
A B C D
A B C
A B
A
```

</details>

<details>
<summary><b>H7. Flipped alphabet triangle 2</b></summary>

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n + 1 - i; j++) {
        System.out.print((char) (i + 64) + " ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
A A A A
B B B
C C
D
```

</details>

<details>
<summary><b>H8. Star cross</b></summary>

- Main diagonal: `i == j`
- Other diagonal: `i + j == n + 1`

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n; j++) {
        if (i == j || i + j == n + 1) {
            System.out.print("* ");
        } else {
            System.out.print("  ");
        }
    }
    System.out.println();
}
```

Output (`n = 5`):

```
*       *
  *   *
    *
  *   *
*       *
```

</details>

<details>
<summary><b>H9. Vertically flipped alphabet triangle 2</b></summary>

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= n - i; j++) {
        System.out.print("  ");
    }
    for (int j = 1; j <= i; j++) {
        System.out.print((char) (i + 64) + " ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
      A
    B B
  C C C
D D D D
```

</details>

<details>
<summary><b>H10. Double flipped triangle</b></summary>

Line `i` has `i - 1` spaces and then the numbers 1 to `n + 1 - i`.

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= i - 1; j++) {
        System.out.print("  ");
    }
    for (int j = 1; j <= n + 1 - i; j++) {
        System.out.print(j + " ");
    }
    System.out.println();
}
```

Output (`n = 4`):

```
1 2 3 4
  1 2 3
    1 2
      1
```

</details>

---

## 16. Quick Revision Cheat Sheet

### Structure (loop limits)

| Shape | Outer `i` | Inner loop(s) |
|---|---|---|
| Rectangle | `1 → rows` | `1 → cols` |
| Square | `1 → n` | `1 → n` |
| Triangle | `1 → n` | `1 → i` |
| Horizontally flipped triangle | `1 → n` | `1 → n+1-i` |
| Vertically flipped triangle | `1 → n` | spaces `1 → n-i`, stars `1 → i` |
| Double flipped triangle | `1 → n` | spaces `1 → i-1`, stars `1 → n+1-i` |
| Rhombus | `1 → n` | spaces `1 → n-i`, stars `1 → n` |
| Pyramid | `1 → n` | spaces `1 → n-i`, stars `1 → 2*i-1` |
| Diamond | `1 → n`, then `1 → n-1` | pyramid, then upside-down pyramid |
| Bridge | top line, then `1 → n-1` | stars `n-i`, spaces `2*i-1`, stars `n-i` |
| Spiral | `1 → 2*n-1` | `1 → 2*n-1` |

### Content (what to print)

| Want | Print |
|---|---|
| Star | `"* "` |
| `1 2 3 4` in each line | `j` |
| `1 1 1`, `2 2 2` | `i` |
| `A B C` | `(char) (j + 64)` |
| `a b c` | `(char) (j + 96)` |
| `A A A`, `B B B` | `(char) (i + 64)` |
| `1 3 5 7` | `2 * j - 1` |
| Continuing numbers | extra variable `a`, then `a++` |
| Blank cell | two spaces |

### Conditions inside a square or rectangle

| Want a star on | Condition |
|---|---|
| Boundary | `i == 1 \|\| i == rows \|\| j == 1 \|\| j == cols` |
| Plus | `i == mid \|\| j == mid`, where `mid = n / 2 + 1` |
| Main diagonal | `i == j` |
| Other diagonal | `i + j == n + 1` |
| Bottom-right triangle | `i + j > n` |
| Alternate cells | `(i + j) % 2 == 0` |

### `nsp` / `nst` starting values

| Pattern | `nsp` start | `nsp` change | `nst` start | `nst` change |
|---|---|---|---|---|
| Vertically flipped triangle | `n - 1` | `-1` | `1` | `+1` |
| Pyramid / diamond top | `n - 1` | `-1` | `1` | `+2` |
| Diamond bottom (`n - 1` lines) | `1` | `+1` | `2*n - 3` | `-2` |
