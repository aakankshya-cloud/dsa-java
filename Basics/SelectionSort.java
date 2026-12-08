package Basics;

public class SelectionSort {
    public int[] selectionSort(int[] arr){
        for(int i = 0; i < arr.length; i++){
            int min = i;
            for(int j = i + 1; j < arr.length; j++){
                if(arr[j] < min){
                    min = j;
                }
            }
            int temp = min;
            min = arr[i];
            arr[i] = temp;
        }
        return arr;
    }
}
