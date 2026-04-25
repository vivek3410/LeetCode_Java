package Arrays;

public class Search_Insert_Postion_35 {

    public static int solution(int[] arr,int target){

        int mid;
        int left = 0;
        int right = arr.length - 1;

        while(left <= right){
            mid = left + (right - left) / 2;

            if(arr[mid] == target){
                return mid;
            }else if(target < arr[mid]){
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }

        return left;
    }
    

    public static void main(String[] args) {
        int[] arr = {2,3,4,5};
        
        System.out.println(solution(arr, 3));

    }
}
