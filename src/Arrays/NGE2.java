package Arrays;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class NGE2 {

    public static List<Integer> NGEIIBruteForce(List<Integer> list){
        int n = list.size();
        List<Integer> result = new ArrayList<>();
        for(int i = 0;i<n;i++){
            result.add(-1);
        }

        for(int i = 0;i<n;i++){
            for(int j = i+1;j <= i - 1 + n;j++){
                int index = j % n;
                if(list.get(index) > list.get(i)){
                    result.set(i, list.get(index));
                    break;
                }
            }
        }

        return result;
    }

    public static List<Integer> NGEIIOptimal(List<Integer> list){
        int n = list.size();

        List<Integer> res = new ArrayList<>();
        Stack<Integer> st = new Stack<>();

        for(int i = 0;i<n;i++){
            res.add(-1);
        }

        for(int i = 2 * n - 1;i>=0;i--){
            while(!st.isEmpty() && st.peek() <= list.get(i % n)){
                st.pop();
            }

            if(i < n){
                res.set(i, st.isEmpty() ? -1 : st.peek());
            }

            st.push(list.get(i % n));
        }

        return res;
    }
    
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();

        list.add(4);
        list.add(11);
        list.add(12);
        list.add(5);

        List<Integer> res = NGEIIOptimal(list);

        for(int i = 0;i<res.size();i++){
            System.out.print(res.get(i) + " ");
        }

        System.out.println();
    }
}
