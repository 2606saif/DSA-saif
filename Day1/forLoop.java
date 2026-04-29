class Solution{
    public int forLoop(int low, int high){
        int result = 0;
        for(int i = low; i<=high; i++){
            result = result + i;
        }
        return result;
    }
}

public class forLoop{
    public static void main(String[] args){
        Solution s = new Solution();
        System.out.println(s.forLoop(1,5));
    }
}