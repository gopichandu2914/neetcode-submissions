class Solution {

    public String encode(List<String> strs) {
        // String str= new String();
        // for(int i=0;i<strs.size();i++)
        // {
        //     str+="258";
        //     str+=strs.get(i);

        //     str+="257";
            
        //     // System.out.println(str);
            
        // }
        // // System.out.println(str);
        // return str;




    //Correct way of approach

    StringBuilder sb = new StringBuilder();
    for(String str:strs)
    {
        sb.append("#").append(str.length()).append("#").append(str);
    }

    return sb.toString();

    }

    public List<String> decode(String str) {
      
    //   if(str.isEmpty())
    //   {
    //     return new ArrayList<String>();
    //   }
    //    String[] strnewone = str.split("257");
       

    //    List<String> newone = new ArrayList<>();
    //    for(int i=0;i<strnewone.length;i++)
    //    {
    //        String s= strnewone[i].replace("258","");
    //         newone.add(s);
    //    }
    //     return newone;



    //Correct way of approach


    List<String> list = new ArrayList<>();

    int i=0;
    while(i<str.length()){

    int j=i+1;
    while(str.charAt(j)!='#')
    {
        j++;
    
    }
    int length = Integer.parseInt(str.substring(i+1,j));
    list.add(str.substring(j+1,j+length+1));
    i = j+length+1;
    }

     return list;
    }

}
