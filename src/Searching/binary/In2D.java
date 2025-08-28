package Searching.binary;

import java.util.Arrays;

//first search for target in simple matrix
public class In2D {
    public static void main(String[] args) {
        int[][] arr = {{1, 2, 3},
                {34, 56, 76},
                {98, 85, 232,91}};
        int target = 91;
        for (int row = 0; row <arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                if (arr[row][col] == target) {
                    System.out.println(row+" "+col);
                }
            }
        }
    }
}
