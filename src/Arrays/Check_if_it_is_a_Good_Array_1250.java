package Arrays;

public class Check_if_it_is_a_Good_Array_1250 {

    public static int gcd(int a,int b){
        if(a == 0){
            return b;
        }else{
            return gcd(b % a,a);
        }
    }

    public static boolean solution(int[] arr){

        int result = arr[0];

        for(int i = 1;i<arr.length;i++){
            result = gcd(result, i);
        }

        return result == 1;
    }
    
    public static void main(String[] args) {
        int[] arr = {12,5,7,23};

        System.out.println(solution(arr));

    }
}
