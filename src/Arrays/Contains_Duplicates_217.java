package Arrays;

import java.util.HashSet;
import java.util.Set;

public class Contains_Duplicates_217 {
    
    public static boolean solution(int[] arr){

        Set<Integer> set = new HashSet<>();

        for(int num:arr){
            if(set.contains(num)){
                return true;
            }
            set.add(num);
        }

        return false;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,1};

        System.out.println(solution(arr));
    }
}
