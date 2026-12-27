package if_Else;

import java.util.Scanner;

public class TernaryIntValue {
    public static void main(String[] args) {
        Scanner sb = new Scanner(System.in);
        int num = sb.nextInt();
        int variable = (num >= 0) ? 100 : 0;
        System.out.println(variable);
    }
}
