class Solution {
    public int smallestSubWithSum(int[] a, int x)
    {
        int l=0,r=0;
        int sum=0;
        int max=Integer.MAX_VALUE;
        while(r<a.length)
        {
            sum+=a[r];
            while(sum>x)
            {
                max=Integer.min(max,r-l+1);
                sum-=a[l];
                l++;
            }
            r++;
        }
        return l!=0? max:0;
    }
}