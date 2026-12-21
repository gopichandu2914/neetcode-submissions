class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        // int left =0;
        // int right =0;
        // List<Integer> ls = new ArrayList<>();
        // while(right<nums.length)
        // {
        //     if(right-left+1==k)
        //     {
        //         int max = Integer.MIN_VALUE;
        //         for(int i=left;i<=right;i++)
        //         {
        //             max =Math.max(max,nums[i]);
        //         }
        //         ls.add(max);
        //         left++;
        //     }
        //     right++;
        // }
        // int[] arr = new int[ls.size()];
        // for(int i=0;i<ls.size();i++)
        // {
        //     arr[i]=ls.get(i);
        // }
        // return arr;



        //Optimised Solution

        int left =0;
        int right = 0;
        List<Integer> ls = new ArrayList<>();
        Deque<Integer> dq = new ArrayDeque<>();

        while(right<nums.length)
        {
            while(!dq.isEmpty() && nums[dq.peekLast()]<nums[right])
            {
                dq.pollLast();
            }  
            dq.addLast(right);

             if(right-left+1==k)
            {
                if(dq.peekFirst()<left)
                {
                    dq.pollFirst();
                }
                ls.add(nums[dq.peekFirst()]);
            left++; 
                
            }
            // System.out.println(dq + " "+ ls+" "+right);
            
            right++;
        }
        int[] arr = new int[ls.size()];
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=ls.get(i);
        }
        return arr;
    }
}
