package Arrays;

import java.util.HashMap;
import java.util.Map;

public class Single_Number_136 {

    public static int solution1(int[] arr){
        int n = arr.length;

        Map<Integer,Integer> map = new HashMap<>();

        for(int elt:arr){
            map.put(elt, map.getOrDefault(map.get(elt), 0) + 1);
        }

        for(Integer key : map.keySet()){
            if(map.get(key) == 1){
                return key;
            }
        }

        return -1;
    }

    public static int solution2(int[] arr){
        int result = 0;

        for(int num:arr){
            result ^= num;
        }

        return result;
    }
    
    public static void main(String[] args) {
        int[] arr = {4,1,2,2,1};

        // System.out.println(solution1(arr));
        System.out.println(solution2(arr));


    }
}
