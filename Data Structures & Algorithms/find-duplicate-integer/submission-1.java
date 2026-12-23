class Solution {
    public int findDuplicate(int[] nums) {
      int slow=0;
      int fast =0;
      int slow2=nums.length-1;
      while(true)
      {

        slow = nums[slow];
        slow2 = nums[slow2];
        fast = nums[nums[fast]];

        if(slow==fast)
        {
            break;
        }
      }
      fast =0;
      while(slow!=fast)
      {
        slow =nums[slow];
        fast = nums[fast];
      }
      return slow;
    
    }
}
