class Solution{
    public int sumDigit(int d){
        int count = 0;
       // int num = d;
        int total = 0;

        while(count<50){
            if(d>0){
                total = total + d;
                count ++;
            }
            d = d + 10;
        }
        return total;
    }
}

public class whilesum {
    public static void main(String[] args){
        Solution s = new Solution();
        
        System.out.println(s.sumDigit(5));
    }
}
