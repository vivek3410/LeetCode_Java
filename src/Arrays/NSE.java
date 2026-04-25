package Arrays;

import java.util.ArrayList;
import java.util.List;

public class NSE {

    public static List<Integer> NSEBruteForce(List<Integer> list){
        int n = list.size();
        List<Integer> res = new ArrayList<>();
        for(int i = 0;i<n;i++){
            res.add(-1);
        }

        for(int i = 0;i<n;i++){
            for(int j = i - 1;j>=0;j--){
                if(list.get(j) < list.get(i)){
                    res.set(i, list.get(j));
                    break;
                }
            }
        }

        return res;
    }
    

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();

        // Main.insert(list);

        List<Integer> res = NSEBruteForce(list);

        Main.print(res);

    }
}
