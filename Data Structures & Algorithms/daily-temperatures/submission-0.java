class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        for(int i=0;i<result.length;i++)
        {
            result[i]=0;
        }

        for(int i=0;i<result.length;i++)
        {
            for(int j=i+1;j<result.length;j++)
            {
                if(temperatures[j]>temperatures[i])
                {
                    result[i]=j-i;
                    break;
                }
            }
        }
        return result;

    }
}
