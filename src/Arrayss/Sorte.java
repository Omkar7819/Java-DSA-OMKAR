package Arrayss;

public class Sorte {

    public static int[] Sortes(int[] arr){
        for(int i=0; i<arr.length-1; i++){
            for(int j=0; j<arr.length-1-i; j++){
                if(arr[j]>arr[j+1]){
                    ArraysIO.swap(arr, j, j+1);
                }
            }
        }
        return arr;

    }

    
    
}
