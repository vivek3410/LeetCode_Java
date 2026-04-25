package Arrays;

public class Numbers_Of_SubArrays_With_LCM_Equals_to_K_2470 {

    public static int gcd(int a,int b){
        if(a == 0){
            return b;
        }else{
            return gcd(b % a,a);
        }
    }

    public static int lcm(int a,int b){
        return (a * b) / gcd(a,b);
    }

    public static int solution(int[] arr , int k){

        int result = 0;

        for(int i = 0;i<arr.length;i++){
            int runningLCM = arr[i];

            for(int j = i;j<arr.length;j++){
                runningLCM = lcm(runningLCM,arr[j]);

                if(runningLCM > k){
                    break;
                }else if(runningLCM == k){
                    result++;
                }
            }
        }

        return result;
    }
    

    public static void main(String[] args) {
        int arr[] = {3,6,2,7,1};

        System.out.println(solution(arr, 6));
    }
}
