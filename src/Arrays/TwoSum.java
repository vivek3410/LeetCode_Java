package Arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    
    public static int[] bruteForce(int[] arr,int target){

        int n = arr.length;

        for(int i = 0;i<n;i++){
            for(int j = i+1;j<n;j++){
                if(arr[i] + arr[j] == target){
                    return new int[]{i,j};
                }
            }
        }

        return new int[]{-1,-1};
    }

    public static int[] optimal(int[] arr,int target){
        int n = arr.length;
        Map<Integer,Integer> map = new HashMap<>();

        for(int i = 0;i<n;i++){

            int comp = target - arr[i];

            if(map.containsKey(comp)){
                return new int[]{map.get(comp),i};
            }

            map.put(arr[i], i);
        }

        return new int[]{-1,-1};
    }



    public static void main(String[] args) {
        int[] arr = Main.insert();

        // System.out.println(Arrays.toString(bruteForce(arr, 9)));
        System.out.println(Arrays.toString(optimal(arr, 9)));

    }

}
