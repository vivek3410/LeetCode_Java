package Arrays;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class NGE {

    public static List<Integer> NGEBruteForce(List<Integer> list){

        List<Integer> result = new ArrayList<>();
        
        for(int i = 0;i<list.size();i++){
            result.add(-1);
        }

        for(int i = 0;i<list.size();i++){
            for(int j = i+1;j<list.size();j++){
                if(list.get(j) > list.get(i)){
                    result.set(i,list.get(j));
                    break;
                }
            }
        }
        System.out.println(result.size());

        

        return result;
    }

    public static List<Integer> NGEStack(List<Integer> list){
        List<Integer> result = new ArrayList<>();
        Stack<Integer> st = new Stack<>();
        
        for(int i = 0;i<list.size();i++){
            result.add(-1);
        }

        for(int i = list.size() - 1;i>=0;i--){

            while(!st.isEmpty() && st.peek() < list.get(i)){
                st.pop();
            }

            if(st.isEmpty()) result.set(i, -1);
            else result.set(i, st.peek());

            st.push(list.get(i));
        }

        return result;
    }
    

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();

        list.add(4);
        list.add(2);
        list.add(6);

        List<Integer> res =  NGEStack(list);

        for(int i = 0;i<res.size();i++){
            System.out.print(res.get(i) + " ");
        }

        System.out.println();
    }
}
