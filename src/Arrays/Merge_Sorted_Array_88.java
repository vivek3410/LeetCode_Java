package Arrays;

import java.util.Arrays;

public class Merge_Sorted_Array_88 {

    public static int[] solution(int[] arr1,int[] arr2){
        int n1 = arr1.length;
        int n2 = arr2.length;
        int i = 0;
        int j = 0;
        int k = 0;
        int[] result = new int[n1 + n2];
        while(i<n1 && j<n2){
            if(arr1[i] > arr2[j]){
                result[k++] = arr2[j];
                j++;
            }else{
                result[k++] = arr1[i];
                i++;
            }
        }

        while(i < n1){
            result[k++] = arr1[i++];
        }

        while(j < n2){
            result[k++] = arr2[j++];
        }

        return result;
    }
    

    public static void main(String[] args) {
        int[] arr1 = {1,3,6};
        int[] arr2 = {2,4,7};


        System.out.println(Arrays.toString(solution(arr1, arr2)));
    }
}
