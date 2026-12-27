package Loops;

public class BasicLoop {

    public static void main(String[] args) {

        for (int i = 0; i < 10; i++) {
            System.out.println("Mukul" + i);
        }

    }

    /*

    ==================== FOR LOOP OBSERVATIONS ====================

    1. < and <= can represent the same range

       i < 12
       and
       i <= 11

       Both produce:
       0, 1, 2, ..., 11

       General:
       i < b  <=>  i <= b - 1
       i <= b <=>  i < b + 1


    2. NUMBER OF ITERATIONS

       If BOTH starting and ending values are included:

       a <= i <= b

       Number of values = b - a + 1

       Example:
       3, 4, 5, 6, 7, 8, 9, 10

       Number of iterations:
       10 - 3 + 1 = 8


    3. UPPER LIMIT EXCLUDED

       If the loop is:

       for (int i = a; i < b; i++)

       Values:
       a, a+1, ..., b-1

       Number of iterations = b - a

       Example:

       for (int i = 3; i < 10; i++)

       Values:
       3, 4, 5, 6, 7, 8, 9

       Number of iterations:
       10 - 3 = 7


    4. QUICK FORMULA

       a <= i <= b
       → b - a + 1 iterations

       a <= i < b
       → b - a iterations


    5. ZERO-BASED LOOP

       for (int i = 0; i < n; i++)

       Values:
       0, 1, 2, ..., n-1

       Number of iterations = n


    6. LAST VALUE OF i

       for (int i = 0; i < 10; i++)

       Last value executed = 9

       Because when i becomes 10:

       10 < 10 → false


       for (int i = 0; i <= 10; i++)

       Last value executed = 10


    7. WHY +1?

       When BOTH endpoints are included:

       3, 4, 5, 6, 7

       Number of values:

       7 - 3 + 1 = 5

       The +1 is required because both 3 and 7 are included.


    ==================== CORE FORMULAS ====================

       a <= i <= b
       → Number of values = b - a + 1

       a <= i < b
       → Number of values = b - a

       i < n
       ↔
       i <= n - 1

    */
}