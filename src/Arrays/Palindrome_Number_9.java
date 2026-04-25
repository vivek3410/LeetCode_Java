package Arrays;

public class Palindrome_Number_9{

    public static boolean solution1(int num){

        if(num < 0){
            return false;
        }
        String numStr = num + "";

        int left = 0;
        int right = numStr.length() - 1;

        while(left < right){
            if(numStr.charAt(left) != numStr.charAt(right)){
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    public static boolean solution2(int num){

        if(num < 0){
            return false;
        }
       
        int temp = num;
        int rev = 0;

        while(num > 0){
            rev = rev * 10 + (num % 10);
            num /= 10;
        }

        return rev == temp;
    }
    
    public static void main(String[] args) {
        int num = 121;

        // System.out.println(solution1(num));
        System.out.println(solution2(num));


    }
}