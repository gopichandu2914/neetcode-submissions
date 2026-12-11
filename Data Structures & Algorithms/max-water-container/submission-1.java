class Solution {
    public int maxArea(int[] heights) {
        int maxarea =Integer.MIN_VALUE;
        int left =0;
        int right =heights.length-1;
        while(left<right)
        {
    int width = right-left;
    maxarea = Math.max(maxarea,width*Math.min(heights[left],heights[right]));
    if(heights[left]<heights[right])
    {
        left++;
    }
    else
    {
        right--;
    }
       
        }
        return maxarea;
    }
}
