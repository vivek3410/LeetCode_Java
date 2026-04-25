package Arrays;

public class Longest_Common_Prefix_14 {

    public static String solution1(String[] strs){

        if(strs.length == 0 || strs == null){
            return "";
        }

        for(int i = 0;i<strs[0].length();i++){
            char ch = strs[0].charAt(i);

            for(int j = 1;j<strs.length;j++){
                if(i == strs[j].length() || strs[j].charAt(i) != ch){
                    return strs[0].substring(0,i);
                }
            }
        }

        return strs[0];
    }
    

    public static void main(String[] args) {
        String[] strs = {"flower","flower","flowed"};

        System.out.println(solution1(strs));
    }
}
