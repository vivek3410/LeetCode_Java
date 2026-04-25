package Arrays;

import java.util.HashMap;
import java.util.Map;

public class Contains_Duplicates_II_219 {

    public static boolean solution(int[] arr,int target){
        Map<Integer,Integer> map = new HashMap<>();

        for(int i = 0;i<arr.length;i++){
            if(map.containsKey(arr[i]) && Math.abs(i - map.get(arr[i])) <= target ){
                return true;
            }
            
            map.put(arr[i], i);
        }

        return false;
    }
    

    public static void main(String[] args) {
        int[] arr = {1,2,3,1};

        System.out.println(solution(arr, 3));
    }
}
