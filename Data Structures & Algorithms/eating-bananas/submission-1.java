class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max =Integer.MIN_VALUE;
        int ans = Integer.MAX_VALUE;
       for(int num:piles)
       {
          max = Math.max(max,num);
       }
       int left =1;
       int right = max;
       while(left<=right)
       {
         int mid = left+(right-left)/2;
         int totalhr =0;
          for(int num:piles)
       {
          totalhr += Math.ceil((double)num/mid);
       }
        if(totalhr<=h)
        {
            ans = Math.min(ans,mid);
            right =mid-1;
          
        }
        else
        {
            left=mid+1;
        }

       }
       return ans;
    }
}
