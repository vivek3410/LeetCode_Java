package Arrays;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static int[] insert(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size: ");
        int size = sc.nextInt();
        int[] arr = new int[size];

        for(int i = 0;i<size;i++){
            System.out.print("Enter the element at index "+ i + " : ");
            arr[i] = sc.nextInt();
        }
        
        sc.close();

        return arr;
    }

    public static void print(int arr[]){
        for(int i = 0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    public static void print(List<Integer> list){
        for(int i = 0;i<list.size();i++){
            System.out.print(list.get(i) + " ");
        }
        System.out.println();
    }
    

    public static void main(String[] args) {

        int arr[] = {2,7,11,15};
        // Two Sum
        // int[] res = TwoSum.twoSum(arr, 9);

        // print(res);

        // Median of Two Sorted Arrays

        int arr1[] = {1,2};
        int arr2[] = {3,4};

        double medianRes = Median.medianOfTwoSortedArrays(arr1, arr2);
        
        System.out.println(medianRes);

        

    }
}
