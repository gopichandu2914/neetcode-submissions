class Solution {
    public String minWindow(String s, String t) {
        int left=0;
        int right =0;
        Map<Character,Integer> map = new HashMap<>();
        Map<Character,Integer> map1 = new HashMap<>();
        for(char val:t.toCharArray())
        {
            map.put(val,map.getOrDefault(val,0)+1);

        }
        int required = map.size();
        int formed =0;
        int minlen =Integer.MAX_VALUE;
        String ans = "";
        int start =0;
        while(right<s.length())
        {
            
            map1.put(s.charAt(right),map1.getOrDefault(s.charAt(right),0)+1);
if(map.containsKey(s.charAt(right)) && map1.get(s.charAt(right)).intValue()==map.get(s.charAt(right)).intValue())
            {
                formed++;
            }
            while(formed==required)
            {
                  if(minlen>right-left+1)
                    {
                        minlen=right-left+1;
                        start =left;
                    }

             if(map.containsKey(s.charAt(left)))
                {
                   
                   map1.put(s.charAt(left),map1.get(s.charAt(left))-1);
                  
                }
                if(map.containsKey(s.charAt(left)) && map1.get(s.charAt(left)).intValue()<map.get(s.charAt(left)).intValue())
                    {
                        formed--;
                    }
                left++;
            }

            
                // while(check(map,map1))
                // {
                //     if(ans.length()>s.substring(left,right+1).length())
                //     {
                //         ans=s.substring(left,right+1);
                //     }
                //    map1.put(s.charAt(left),map1.get(s.charAt(left))-1);
                //    left++;
                // }  
                
           
            right++;
        }
            if(minlen ==Integer.MAX_VALUE)
            {
                return "";
            }

        
        return s.substring(start,start+minlen);
       
    }

    
    // public boolean check(Map<Character,Integer>map,Map<Character,Integer>map1)
    // {
    //     boolean val = true;
    //     for(char key:map.keySet())
    //     {
    //         if(map1.containsKey(key))
    //         {
    //             if(map.get(key)<=map1.get(key))
    //             {
    //                 val&=true;
    //             }
    //             else
    //             {
    //                 val&=false;
    //             }
    //         }
    //         else 
    //         {
    //             val&=false;
    //         }
    //     }

    //     return val;
    // }
    
    }

