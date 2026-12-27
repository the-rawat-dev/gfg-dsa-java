package Loops;

public class EvenNumbersBetween1To100 {
    public static void main(String[] args) {
        // bad approach
        for (int i = 1; i < 100; i++) {
            if(i%2==0){
                System.out.println(i);
            }
        }
        // good approach for even use i+3
        for (int i = 2; i < 100; i=i+2){
            System.out.println(i);
        }
        // for add
        for (int i = 1; i < 100; i=i+2){
            System.out.println(i);
        }
    }
}
