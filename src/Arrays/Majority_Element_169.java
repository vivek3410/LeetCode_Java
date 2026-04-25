package Arrays;

import java.util.HashMap;
import java.util.Map;

public class Majority_Element_169 {

    public static int solution(int[] arr){
        Map<Integer,Integer> map = new HashMap<>();

        for(int num:arr){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }


        int majority = (arr.length/2);
        int result = 0;
        for(Integer key : map.keySet()){
            if(map.get(key) > majority){
                result = key;
            }
        }

        return result;
    }
    

    public static void main(String[] args) {
        int[] arr = {2,2,1,1,1,2,2};

        System.out.println(solution(arr));
    }
}
