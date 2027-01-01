class Solution {
    public int numSubarraysWithSum(int[] nums, int sum) 
    {
        return check(nums,nums.length,sum) - check(nums,nums.length,sum-1);
    }
    public int check(int[] a,int n,int sum)
    {
        int s=0;
        int r=0,l=0;
        int c=0;
        while(r<n)
        {
            s+=a[r];
            while(s>sum && l<=r)
            {
                s-=a[l];
                l++;
            }
            c+=(r-l+1);
            r++;
        }
        return c;
    }
}