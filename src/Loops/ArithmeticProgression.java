package Loops;

public class ArithmeticProgression {

    public static void main(String[] args) {

    }

    /*
    ================================================================
                    ARITHMETIC PROGRESSION (AP)
    ================================================================

    1. WHAT IS AN AP?

       A sequence where the difference between consecutive terms
       is always the same.

       Example:

       2, 5, 8, 11, 14, ...

       Difference:

       5 - 2 = 3
       8 - 5 = 3
       11 - 8 = 3

       Common Difference (d) = 3


    2. IMPORTANT VARIABLES

       a  = first term
       d  = common difference
       n  = number of terms
       an = nth term


    3. COMMON DIFFERENCE

       d = an - a(n-1)

       More commonly:

       d = a2 - a1

       Example:

       2, 5, 8, 11

       d = 5 - 2
         = 3


    4. nth TERM FORMULA

       an = a + (n - 1)d

       Where:

       a = first term
       n = term position
       d = common difference

       Example:

       AP = 2, 5, 8, 11, ...

       a = 2
       d = 3

       5th term:

       an = a + (n - 1)d
          = 2 + (5 - 1)3
          = 2 + 12
          = 14


    5. FINDING NUMBER OF TERMS

       Starting with:

       an = a + (n - 1)d

       Rearranging:

       an - a = (n - 1)d

       (an - a) / d = n - 1

       n = ((an - a) / d) + 1

       Example:

       AP = 2, 5, 8, ..., 20

       a = 2
       an = 20
       d = 3

       n = ((20 - 2) / 3) + 1
         = 18 / 3 + 1
         = 7

       Terms:

       2, 5, 8, 11, 14, 17, 20

       Total = 7


    6. GENERATING AP USING A LOOP

       Example:

       AP = 2, 5, 8, 11, 14

       Start:

       current = 2

       Then:

       2 + 3 = 5
       5 + 3 = 8
       8 + 3 = 11
       11 + 3 = 14

       General idea:

       current = current + d


    7. AP USING nth TERM FORMULA

       For every position i:

       term = a + (i - 1)d

       Example:

       a = 2
       d = 3

       i = 1:

       2 + (1 - 1)3 = 2

       i = 2:

       2 + (2 - 1)3 = 5

       i = 3:

       2 + (3 - 1)3 = 8


    8. AP WITH NEGATIVE DIFFERENCE

       Example:

       20, 17, 14, 11, 8, ...

       a = 20
       d = -3

       Because:

       17 - 20 = -3
       14 - 17 = -3

       Therefore:

       an = a + (n - 1)d


    9. AP WITH d = 0

       Example:

       5, 5, 5, 5, 5, ...

       d = 0

       Every term is the same.


    ================================================================
                         LOOP CONNECTION
    ================================================================

       AP:

       2, 5, 8, 11, 14, ...

       a = 2
       d = 3

       Loop idea:

       Start from 2.
       Repeatedly add 3.

       current = current + d


    ================================================================
                         IMPORTANT FORMULAS
    ================================================================

       Common Difference:

       d = a(n) - a(n-1)

       nth Term:

       an = a + (n - 1)d

       Number of Terms:

       n = ((an - a) / d) + 1

       Next Term:

       nextTerm = currentTerm + d


    ================================================================
                         LOOP PRACTICE
    ================================================================

    LEVEL 1 — BASIC AP DISPLAY

    Q1. Display:
        2, 5, 8, 11, 14, ...
        up to 10 terms.

    Q2. Display:
        3, 7, 11, 15, ...
        up to 15 terms.

    Q3. Display:
        10, 15, 20, 25, ...
        up to 20 terms.

    Q4. Display:
        50, 45, 40, 35, ...
        up to 10 terms.

    Q5. Display:
        100, 90, 80, 70, ...
        up to 15 terms.


    LEVEL 2 — DISPLAY UP TO A LIMIT

    Q6. Display:
        2, 5, 8, 11, ...
        Stop when the term becomes greater than 50.

    Q7. Display:
        5, 9, 13, 17, ...
        Stop when the term becomes greater than 100.

    Q8. Display:
        100, 95, 90, 85, ...
        Stop when the term becomes less than 20.

    Q9. Display:
        3, 6, 9, 12, ...
        Stop at 60.


    LEVEL 3 — FIND nth TERM

    Q10.
        a = 2
        d = 3

        Print the 15th term.

    Q11.
        a = 10
        d = 5

        Print the 20th term.

    Q12.
        a = 50
        d = -4

        Print the 12th term.

    Q13.
        a = 7
        d = 7

        Print the 25th term.


    LEVEL 4 — FIND NUMBER OF TERMS

    Q14.
        AP = 2, 5, 8, ... 50

        Find how many terms are present.

    Q15.
        AP = 10, 15, 20, ... 100

        Find the number of terms.

    Q16.
        AP = 100, 95, 90, ... 20

        Find the number of terms.


    LEVEL 5 — GENERATE USING CURRENT TERM

    Q17.
        a = 2
        d = 3

        Generate 20 terms using:

        current = current + d

        Do NOT use the nth-term formula.

    Q18.
        a = 100
        d = -5

        Generate 15 terms.

    Q19.
        a = 7
        d = 7

        Generate 10 terms.


    LEVEL 6 — REVERSE THINKING

    Q20.
        First term = 5
        Last term = 50
        Common difference = 5

        Find the number of terms.

    Q21.
        First term = 3
        Number of terms = 20
        Common difference = 4

        Find the last term.

    Q22.
        First term = 100
        Number of terms = 15
        Common difference = -5

        Find the last term.

    Q23.
        7, 12, 17, 22, ...

        Find:
        a
        d
        10th term
        20th term


    LEVEL 7 — LOOP + MATHEMATICAL THINKING

    Q24.
        Print only the terms of:

        2, 5, 8, 11, ...

        that are even.

    Q25.
        Print only the terms of:

        3, 6, 9, 12, ...

        that are divisible by 4.

    Q26.
        Count how many terms in:

        2, 5, 8, 11, ... up to 100

        are even.

    Q27.
        Find the sum of:

        2 + 5 + 8 + 11 + ... + 50

        using a loop.

        Do NOT use the AP sum formula.

    Q28.
        Find the sum of:

        100 + 95 + 90 + ... + 20

        using a loop.


    ================================================================
                         IMPORTANT PATTERN
    ================================================================

       AP:

       a, a+d, a+2d, a+3d, ...


       nth term:

       an = a + (n-1)d


       LOOP THINKING:

       Start:

       current = a


       Every iteration:

       print current
       current = current + d


       For positive d:

       current increases.


       For negative d:

       current decreases.


    ================================================================
                    TWO WAYS TO GENERATE AN AP
    ================================================================

    METHOD 1 — USING FORMULA

       term = a + (i - 1) * d;


    METHOD 2 — USING CURRENT TERM

       int current = a;

       for (...) {
           System.out.println(current);
           current = current + d;
       }


    IMPORTANT:

       For loop mastery, practice METHOD 2.

       It makes you understand what the loop is actually doing
       instead of only applying the mathematical formula.


    ================================================================
    */
}
