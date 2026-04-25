package Arrays;

public class Median {

    public static void bubbleSort(int arr[]){
        for(int i = 0;i<arr.length;i++){
            for(int j = 0;j<arr.length-1-i;j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }
    
    public static double medianOfTwoSortedArrays(int[] arr1,int[] arr2){


        int[] mergedArray = new int[arr1.length+arr2.length];

        int i = 0;
        int j = 0;

        while(i != arr1.length){
            mergedArray[i] = arr1[i];
            i++;
        }

        while(j != arr2.length){
            mergedArray[i] = arr2[j];
            j++;
            i++;
        }

        bubbleSort(mergedArray);

        Main.print(mergedArray);

        int n = mergedArray.length;

        if(n % 2 != 0){
            return mergedArray[n/2];
        }else {
            return (mergedArray[n/2] + mergedArray[(n/2)-1]) / 2.0;
        }
    }
}
