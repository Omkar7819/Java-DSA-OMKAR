package Arrayss;

public class sumofelmentarray {

    public static void main(String[] args) {
        int[] arr = ArraysIO.input();

        int sum = 0;
        for(int i=0; i<arr.length; i++){
                sum += arr[i];
        }
        System.out.println("Sum of Array is :"+sum);
    }
    
}
