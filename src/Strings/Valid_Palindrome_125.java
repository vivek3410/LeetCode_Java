package Strings;

public class Valid_Palindrome_125 {

    public static boolean solution(String s){
        // StringBuilder sb = new StringBuilder();

        s = s.toLowerCase().replaceAll("[^a-z0-9]", "");

//         for(int i = 0;i<s.length();i++){
//             char ch = s.charAt(i);
//             if(Character.isLetter(ch) || Character.isDigit(ch)){
//                 sb.append(ch);
//             }
//         }
// 
//         String result = sb.toString().toLowerCase();

        int left = 0;
        int right = s.length() - 1;

        while(left < right){
            if(s.charAt(left) != s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
    
    public static void main(String[] args) {
        String s = "A man, a plan, a canal: Panama";

        System.out.println(solution(s));
    }
}
