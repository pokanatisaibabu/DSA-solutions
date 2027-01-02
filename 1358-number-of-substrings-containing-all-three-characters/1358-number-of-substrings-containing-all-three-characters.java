class Solution {
    public int numberOfSubstrings(String s)
    {
        return check(s,s.length(),3);
    }
    public int check(String s,int n,int k)
    {
        HashMap<Character,Integer> h=new HashMap<>();
        int l=0,r=0,c=0;
        while(r<n)
        {
            char ch=s.charAt(r);
            h.put(ch,h.getOrDefault(ch,0)+1);
            while(h.size()==k)
            {
                h.put(s.charAt(l),h.get(s.charAt(l))-1);
                if(h.get(s.charAt(l))==0)
                {
                    h.remove(s.charAt(l));
                }
                l++;
            }
            c+=l;
            r++;
        }
        return c;
    }
}