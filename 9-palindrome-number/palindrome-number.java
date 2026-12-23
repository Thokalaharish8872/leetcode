class Solution {
    public boolean isPalindrome(int x) {
        int x1 = x;
            int rem;
            long sum=0;

            while(x1>0){
                rem = x1%10;
                x1 = x1/10;
                sum=(sum+rem)*10;
            }
            sum/=10;
            if(sum==x){
                return true;
            }
            return false;
        
    }
}