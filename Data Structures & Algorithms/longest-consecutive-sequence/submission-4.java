class Solution {
    public int longestConsecutive(int[] nums) {
    //    Arrays.sort(nums);
    // if(nums.length==0)
    // {
    //     return 0;
    // }
    //    int count=1;
    //    int max =1;
    //    for(int i=1;i<nums.length;i++)
    //    {
    //     if(nums[i-1]!=nums[i]){
    //     if(nums[i-1]+1==nums[i])
    //     {
    //        count++;
    //     }
    //     else
    //     {
    //         count=1;
    //     }
    //     }
    //      max = Math.max(max,count);
    //    }
    //    return max;


    //optimal solution using HashSet
    HashSet<Integer> set = new HashSet<>();
    int max=0;
    for(int num:nums)
    {
        set.add(num);
    }
    for(int num:set)
    {
        if(!set.contains(num-1))
        {
            int length=1;
            while(set.contains(num+length))
            {
                length++;
            }
            max =Math.max(max,length);
        }
    }
    return max;

    }
}
