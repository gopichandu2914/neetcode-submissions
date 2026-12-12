class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int k = s1.length();
        int left=0;
        int right = 0;
        char[] arr = s1.toCharArray();
        Arrays.sort(arr);
        s1 = new String(arr);
        while(right<s2.length())
        {
            if(right-left+1==k)
            {
                String ans = s2.substring(left,right+1);
                char[] arr2 = ans.toCharArray();
                Arrays.sort(arr2);
                String s = new String(arr2);
                if(s.equals(s1))
                {
                    return true;
                }
                else
                {
                    left++;
                }
            }
            right++;
        }
        return false;
    }
}
