class Solution {

    public String encode(List<String> strs) {
        String str= new String();
        for(int i=0;i<strs.size();i++)
        {
            str+="258";
            str+=strs.get(i);

            str+="257";
            
            // System.out.println(str);
            
        }
        // System.out.println(str);
        return str;
    }

    public List<String> decode(String str) {
      
      if(str.isEmpty())
      {
        return new ArrayList<String>();
      }
       String[] strnewone = str.split("257");
       

       List<String> newone = new ArrayList<>();
       for(int i=0;i<strnewone.length;i++)
       {
           String s= strnewone[i].replace("258","");
            newone.add(s);
       }
        return newone;
    }
}
