package org.twosum;

public class Main {

    public static void twoSums(int[] array, int target){
        int left = 0;
        int right = array.length - 1;

        int first = array[left];
        int second = array[right];

        boolean found = false;

        while (left < right){
            if (array[left] + array[right] == target){
                first = array[left];
                second = array[right];
                found = true;
                break;
            }

            if (array[left] + array[right] < target){
                left++;
            } else {
                right--;
            }
        }

        if (found)
            System.out.println("first: " + first + ", " + second);
        else
            System.out.println("Pair not found");

    }

    public static void main(String[] args) {
        int[] array = {1,2,5,6,7,8};
        twoSums(array, 8);
    }
}