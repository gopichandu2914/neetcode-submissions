class Solution {
    public int characterReplacement(String s, int k) {
    //     char[] arr = s.toCharArray();
    //     char val = s.charAt(0);
    //     int left=0;
    //     int right =0;
    //     int max = Integer.MIN_VALUE;
    //     while(k>0 && right<s.length())
    //     {
             
    //         if(val!=s.charAt(right))
    //         {
    //             if(k>0)
    //             {
    //                 arr[right]=val;
    //                 k--;
    //             }
                 
    //         }
                 
    //         right++;
    //     }
    //  max = Math.max(max,right-left+1);
    //     return max;


    // first approach is not crrct have logical mistakes and longest repeating needs sliding window technique

//1.frequent characters 2.replacements comparing with k 3. window vadlidation think about three


        Map<Character,Integer> map = new HashMap<>();
        int max = Integer.MIN_VALUE;
        int left =0;
        int right = 0;
        while(right<s.length())
        {
            map.put(s.charAt(right),map.getOrDefault(s.charAt(right),0)+1);
            
            int total =0;
            int high = Integer.MIN_VALUE;
            for(char c : map.keySet())
            {
                total+=map.get(c);
                if(high<map.get(c))
                {
                    high = map.get(c);
                    
                }
            }
            total-=high;
            if(total<=k)
            {
                max= Math.max(max,right-left+1);
            }
            else
            {
            //    while(total>k)
            //    {
                map.put(s.charAt(left),map.get(s.charAt(left))-1);
                left++;
            //     total--;
            //    }
            }
            right++;
        }
     
        return max;
    }
}
