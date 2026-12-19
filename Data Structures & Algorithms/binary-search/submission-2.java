class Solution {
    public int search(int[] nums, int target) {
        // int num= Arrays.binarySearch(nums,target);
        // return (num>=0)? num:-1;
       
       int left =0;
       int high = nums.length-1;
       while(left<=high)
       {
        int mid = left+ (high-left)/2;
        if(nums[mid]==target)
        {
            return mid;
        }
        else if(nums[mid]>target)
        {
            high = mid-1;
        }
        else if(nums[mid]<target)
        {
            left = mid+1;
        }
        
       }
       return -1;

    }
}
