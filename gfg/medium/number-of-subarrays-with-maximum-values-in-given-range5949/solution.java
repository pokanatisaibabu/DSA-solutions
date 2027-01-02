class Solution 
{
    public int countSubarrays(int[] arr, int l, int r) 
    {
        return check(arr,arr.length,r)-check(arr,arr.length,l-1);
    }
    public int check(int[] a,int n,int k)
    {
        int l=0,r=0,c=0;
        int total=0;
        for(int arr:a)
        {
            if(arr<=k)
            {
                c++;
            }
            else
            {
                c=0;
            }
            total+=c;
        }
        return total;
    }
}