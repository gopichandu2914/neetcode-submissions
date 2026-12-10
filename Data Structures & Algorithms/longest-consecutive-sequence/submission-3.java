class Solution {
    public int longestConsecutive(int[] nums) {
    //     List<Integer> list = new ArrayList<>();
       Arrays.sort(nums);
    //    for(int num:nums)
    //    {
    //      if(!list.contains(num))
    //      {
    //         list.add(num);
    //      }
    //    }
    if(nums.length==0)
    {
        return 0;
    }
       int count=1;
       int max =1;
       for(int i=1;i<nums.length;i++)
       {
        if(nums[i-1]!=nums[i]){
        if(nums[i-1]+1==nums[i])
        {
           count++;
        }
        else
        {
            count=1;
        }
        }
         max = Math.max(max,count);
       }
       return max;
    }
}
