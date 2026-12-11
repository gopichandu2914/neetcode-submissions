class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        // Arrays.sort(nums);
        // HashSet<List<Integer>> set = new HashSet<>();
        // List<List<Integer>> list1 = new ArrayList<>();
        // for(int i=0;i<nums.length;i++)
        // {
        //     for(int j=i+1;j<nums.length;j++)
        //     {
        //         for(int k=j+1;k<nums.length;k++)
        //         {
        //             if(nums[i]+nums[j]+nums[k]==0)
        //             {
        //                 List<Integer> list = new ArrayList<>();
        //                 list.add(nums[i]);
        //                 list.add(nums[j]);
        //                 list.add(nums[k]);
        //                 set.add(list);
        //             }
        //         }
        //     }
        // }

        // for(List<Integer> val:set)
        // {
        //     list1.add(val);
        // }
        // return list1;



        //34 passed for last one Test case approach
        List<List<Integer>> list = new ArrayList<>();
        HashSet<List<Integer>> set = new HashSet<>();

        Arrays.sort(nums);
    
        
        for(int i=0;i<nums.length-1;i++)
        {
            int left =i+1;
            int right =nums.length-1;
            while(left<right)
            {
            int sum = nums[i]+nums[left]+nums[right];
            if(sum==0)
            {
                 List<Integer> list1 = new ArrayList<>();
                 
                 list1.add(nums[left]);
                 list1.add(nums[right]);
                 list1.add(nums[i]);
                 Collections.sort(list1);
                 set.add(list1);
            }
            if(sum<0)
            {
                left++;
            }
            else
            {
                right--;
            }
            }

        }
        for(List<Integer> val:set)
        {
            list.add(val);
        }
        return list;
    }
}
