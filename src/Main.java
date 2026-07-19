import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println(" Домашняя работа № 8  ");
        System.out.println(" Задание № 1 " ) ;
        int []  numbers   = new int[9] ;
        numbers [0] = 1;
        numbers [1] = 2;
        numbers [2] = 3;
        numbers [3] = 4;
        numbers [4] = 5;
        numbers [5] = 6;
        numbers [6] = 7;
        numbers [7] = 8;
        numbers [8] = 9;


        double [] fractions = { 1.76 ,7.948 , 5.4};


        char[] letters = {'A', 'B', 'C'};


        System.out.println(" Задача № 2");

        for (int i = 0; i < numbers.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(numbers[i]);
        }
        System.out.println();

        for (int i = 0; i < fractions.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(fractions[i]);
        }
        System.out.println();

        for (int i = 0; i < letters.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(letters[i]);
        }
        System.out.println();

        System.out.println(" Задание № 3 ");

        for (int i = numbers.length - 1; i >= 0; i--) {
            if (i < numbers.length - 1) {
                System.out.print(", ");
            }
            System.out.print(numbers[i]);
        }
        System.out.println();

        for (int i = fractions.length - 1; i >= 0; i--) {
            if (i < fractions.length - 1) {
                System.out.print(", ");
            }
            System.out.print(fractions[i]);
        }
        System.out.println();

        for (int i = letters.length - 1; i >= 0; i--) {
            if (i < letters.length - 1) {
                System.out.print(", ");
            }
            System.out.print(letters[i]);
        }
        System.out.println();

        System.out.println(" задача № 4");

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 != 0) {
                numbers[i] += 1;
            }
        }

        System.out.println(Arrays.toString(numbers));


    }
}
