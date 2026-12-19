class TimeMap {
      HashMap<String,List<List<String>>> map;
    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(map.containsKey(key))
        {
            map.get(key).add(Arrays.asList(value,String.valueOf(timestamp)));
        }else
        {
        map.put(key,new ArrayList<>());
        map.get(key).add(Arrays.asList(value,String.valueOf(timestamp)));
        
        }
    }
    
    public String get(String key, int timestamp) {
        if(map.containsKey(key))
        {
            List<List<String>> ls1=map.get(key);
            for(int i=ls1.size()-1;i>=0;i--){
            List<String> ls= ls1.get(i);
            int time = Integer.parseInt(ls.get(ls.size()-1));
            if(time<=timestamp)
            {
                return ls.get(0);
            }
            }
           
        }
        return "";
    }
}
