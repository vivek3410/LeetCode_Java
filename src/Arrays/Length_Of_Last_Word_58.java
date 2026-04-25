package Arrays;

public class Length_Of_Last_Word_58 {

    public static int solution1(String s){

        String[] strs = s.split(" ");

        return strs[strs.length - 1].length();
    }

    public static int solution2(String s){

        int end = s.length() - 1;

        while(end >= 0 && s.charAt(end) == ' '){
            end--;
        }

        int start = end;

        while(start >= 0 && s.charAt(start) != ' '){
            start--;
        }

        return end - start;
    }
    
    public static void main(String[] args) {
        String s = "hello world";

        // System.out.println(solution1(s));
        System.out.println(solution2(s));

    }
}
