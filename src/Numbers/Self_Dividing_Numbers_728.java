package Numbers;

import java.util.ArrayList;
import java.util.List;

public class Self_Dividing_Numbers_728 {

    public static List<Integer> solution(int left,int right){
        List<Integer> list = new ArrayList<>();

        for(int i = left;i<= right;i++){
            boolean isDivisible = true;
            int temp = i;

            while(temp > 0){
                int digit = temp % 10;
                if(digit == 0 || (digit != 0 && i % digit != 0)){
                    isDivisible = false;
                }
                temp /= 10;
            }

            if(isDivisible){
                list.add(i);
            }
        }

        return list;
    }
    
    public static void main(String[] args) {
        int left = 1;
        int right = 22;


        System.out.println(solution(left, right));

    }
}
