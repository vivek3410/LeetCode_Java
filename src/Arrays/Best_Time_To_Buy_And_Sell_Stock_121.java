package Arrays;

public class Best_Time_To_Buy_And_Sell_Stock_121 {

    public static int solution1(int[] arr){
        int n = arr.length;
        int min = Integer.MAX_VALUE;
        int maxProfit = 0;
        for(int i = 0;i<n;i++){
            if(arr[i] < min){
                min = arr[i];
            }

            int currProfit = arr[i] - min;

            if(currProfit > maxProfit){
                maxProfit = currProfit;
            }
        }

        return maxProfit;
    }

    public static int solution2(int[] arr){
        int n = arr.length;
        int min = Integer.MAX_VALUE;
        int maxProfit = 0;
        
        for(int i = 0;i<n;i++){
            min = Math.min(arr[i],min);
            maxProfit = Math.max(maxProfit, arr[i] - min);
        }

        return maxProfit;
    }
    
    public static void main(String[] args) {
        int[] arr = {7,1,5,3,6,4};

        // System.out.println(solution1(arr));
        System.out.println(solution2(arr));

    }
}
