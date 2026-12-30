class Solution 
{
    public String kthDistinct(String[] arr, int k)  
    {
        int n=arr.length;
        Map<String, Integer> mp=new HashMap<>();
        for(String str: arr)
            mp.put(str, mp.getOrDefault(str,0)+1);
        int count=0;
        for(String str: arr)
        {
            if(mp.get(str)==1)
            {
                count++;
                if(count==k)
                    return str;
            } 
        }
        return "";
    }
}