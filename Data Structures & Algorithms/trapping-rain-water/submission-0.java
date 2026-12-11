class Solution {
    public int trap(int[] nums) {
        int[] maxRightArray = new int[nums.length];
        int max = Integer.MIN_VALUE;
        for(int i=nums.length-1;i>=0;i--)
        {
            max = Math.max(max,nums[i]);
            maxRightArray[i]=max;
        }
        int maxleft = Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<nums.length;i++)
        {
            maxleft = Math.max(maxleft,nums[i]);
           sum=sum+Math.min(maxleft,maxRightArray[i])-nums[i];
        }
        return sum;
    }
}
