class Solution 
{
    public int secondHighest(String s) 
    {
        int n=s.length();
        List<Integer> list = new ArrayList<>();
        char ch;
        for(int i=0; i<n; i++)
        { 
            ch=s.charAt(i);
            if(Character.isDigit(ch) && !list.contains(ch-'0'))
                list.add(ch-'0');
        }
        Collections.sort(list, Collections.reverseOrder());
        if(list.size()>1)
           return list.get(1);
        return -1;           
    }
}