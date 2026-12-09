class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        List<Integer>[] arr = new ArrayList[nums.length+1];
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=new ArrayList<>();
        }
        for(int num:nums)
        {
            map.put(num,map.getOrDefault(num,0)+1);
            arr[map.get(num)].add(num);
        }
        int k1=0;
        Set<Integer> set = new HashSet<>();
        for(int i=arr.length-1;i>=0;i--)
        {
            List<Integer> list = arr[i];
           for(int j=list.size()-1;j>=0;j--)
           {
            if(set.size()<k)
            {
                set.add(list.get(j));
            }
           }
        }

        int[] arr1 = new int[k];
        for(int num:set)
        {
            arr1[k1++]=num;
        }

        return arr1;

        }
}
