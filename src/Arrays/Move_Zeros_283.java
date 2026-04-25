package Arrays;

import java.util.Arrays;

public class Move_Zeros_283 {

    public static void solution(int[] arr){
        int n = arr.length;

        int left = 0;

        for(int right = 0;right<n;right++){
            if(arr[right] != 0){
                int temp = arr[right];
                arr[right] = arr[left];
                arr[left] = temp;
                left++;
            }
        }
    }
    


    public static void main(String[] args) {
        int[] arr = {2,0,1,0,3,0,0,4,2};

        solution(arr);

        System.out.println(Arrays.toString(arr));
    }
}
