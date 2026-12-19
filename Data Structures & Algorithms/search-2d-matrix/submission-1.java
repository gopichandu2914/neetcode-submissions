class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
            // for(int[] arr:matrix)
            // {
            //     int[] nums = arr;
            //     int left =0;
            //     int right = nums.length-1;
            //     while(left<=right)
            //     {
            //         int mid = left+(right-left)/2;
            //         if(nums[mid]==target)
            //         {
            //             return true;
            //         }
            //         else if(nums[mid]>target)
            //         {
            //             right =mid-1;
            //         }
            //         else
            //         {
            //             left = mid+1;
            //         }
            //     }
            // }
            // return false;


            //Optimised Solution

            for(int i=0;i<matrix.length;i++)
            {
                int left =0;
                int right = (matrix.length*(matrix[0].length))-1;

                while(left<=right)
                {
                    int mid = left+(right-left)/2;
                    int col = mid%matrix[0].length;
                    int row = mid/matrix[0].length;

                    if(matrix[row][col]==target)
                    {
                        return true;
                    }
                    else if(matrix[row][col]>target)
                    {
                        right=mid-1;
                    }
                    else
                    {
                        left=mid+1;
                    }
                }
            }
            return false;
    }
}
