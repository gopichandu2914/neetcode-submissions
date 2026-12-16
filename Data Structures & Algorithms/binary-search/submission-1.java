class Solution {
    public int search(int[] nums, int target) {
        int num= Arrays.binarySearch(nums,target);
        return (num>=0)? num:-1;
    }
}
