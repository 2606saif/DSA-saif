import java.util.Arrays;

class Solution{
      int[] arrayReverse(int[] arr, int n){
        int left = 0;
        int right = n-1;

        while(left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
        return arr;
    }
}

public class reverse{
    public static void main(String[] args){
        int[] arr1 = {1,2,3,4,5};
        Solution s = new Solution();
        int[] result = s.arrayReverse(arr1,arr1.length);
        System.out.println(Arrays.toString(result));
    }
}