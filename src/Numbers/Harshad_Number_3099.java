package Numbers;

public class Harshad_Number_3099 {

    public static int solution(int x){
        int temp = x;
        int sum = 0;

        while(temp > 0){
            sum += temp % 10;
            temp /= 10;
        }

        return x % sum == 0 ? sum : -1;
    }
    
    public static void main(String[] args) {
        // int x = 18;
        int x = 23;

        System.out.println(solution(x));

    }
}
