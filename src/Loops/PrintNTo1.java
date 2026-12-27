package Loops;

public class PrintNTo1 {

    public static void main(String[] args) {

        int n = 12;

        for (int i = n; i >= 1; i--) {
            System.out.println(i);
        }

    }

    /*

    ==================== DECREASING LOOP OBSERVATIONS ====================

    1. BASIC DECREASING LOOP

       for (int i = n; i >= 1; i--)

       If n = 12:

       Values:
       12, 11, 10, 9, ..., 3, 2, 1

       Number of iterations:
       12 - 1 + 1 = 12


    2. DECREASING LOOP WITH 0 INCLUDED

       for (int i = n; i >= 0; i--)

       If n = 12:

       Values:
       12, 11, 10, ..., 2, 1, 0

       Number of iterations:
       12 - 0 + 1 = 13


    3. IMPORTANT DIFFERENCE

       i >= 1

       → 1 is included
       → 0 is NOT included

       i >= 0

       → 0 is included


    4. NUMBER OF ITERATIONS

       If decreasing from a HIGH value to a LOW value
       and BOTH are included:

       a >= i >= b

       Number of values = a - b + 1


       Example:

       12, 11, 10, ..., 3, 2, 1

       Number of iterations:

       12 - 1 + 1 = 12


    5. IF THE LOWER LIMIT IS EXCLUDED

       Example:

       for (int i = 12; i > 1; i--)

       Values:

       12, 11, 10, ..., 3, 2

       Number of iterations:

       12 - 1 = 11


    6. < and <= OBSERVATION

       Increasing:

       i < 12
       and
       i <= 11

       represent the same values:

       0, 1, 2, ..., 11


       Decreasing:

       i > 1
       and
       i >= 2

       represent the same values when starting from 12:

       12, 11, 10, ..., 3, 2


    7. LAST VALUE

       for (int i = 12; i >= 1; i--)

       Last value executed = 1

       After that:

       i becomes 0

       0 >= 1 → false


    8. DECREASING BY 1

       i--

       means:

       i = i - 1

       Example:

       12 → 11 → 10 → 9 → ...


    9. GENERAL FORMULA

       Decreasing + BOTH endpoints included:

       high >= i >= low

       Number of iterations = high - low + 1


       Decreasing + lower endpoint excluded:

       high >= i > low

       Number of iterations = high - low


    ==================== CORE FORMULAS ====================

       Increasing:

       low <= i <= high
       → high - low + 1


       Increasing:

       low <= i < high
       → high - low


       Decreasing:

       high >= i >= low
       → high - low + 1


       Decreasing:

       high >= i > low
       → high - low


    */
}