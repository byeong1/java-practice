package src;

import java.util.Arrays;

public class Array {
    public static void main(String[] args) {
        // int singleArr[] = {1, 2, 3, 4, 5};

        // for (int element : singleArr) {
        //     System.out.println(element);
        // }

        int[][] twoArr = {
                {1, 2, 3},
                {4, 5, 6}
        };

        for (int elementI[] : twoArr) {
            System.out.print("elementI : " + Arrays.toString(elementI));
            System.out.println();
            for (int elementJ : elementI) {
                System.out.print("elementJ : " + elementJ + " ");
                System.out.println();
            }
            System.out.println();
        }
    }
}
