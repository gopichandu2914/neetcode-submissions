class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> list = new ArrayList<>();
        Map<String,List<String>> map = new HashMap<>();
        for(int i=0;i<strs.length;i++)
        {
            char[] arr = strs[i].toCharArray();
            Arrays.sort(arr);
            String val = new String(arr);
            if(map.containsKey(val))
            {
                map.get(val).add(strs[i]);
            }
            else
            {
                map.put(val,new ArrayList<>());
                map.get(val).add(strs[i]);
            }
      }  
    //   for(String v: map.keySet())
    //   {
    //     System.out.println(v);
    //   }
        for(List<String> val:map.values())
        {
            // System.out.println(val);
            list.add(val);
        }
        return  list;
    }
}
