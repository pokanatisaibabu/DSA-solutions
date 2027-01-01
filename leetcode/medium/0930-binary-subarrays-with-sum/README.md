# Binary Subarrays With Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a binary array `nums` and an integer `goal`, return *the number of non-empty **subarrays** with a sum* `goal`.

A **subarray** is a contiguous part of the array.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,0,1,0,1], goal = 2
Output: 4
Explanation: The 4 subarrays are bolded and underlined below:
[1,0,1,0,1]
[1,0,1,0,1]
[1,0,1,0,1]
[1,0,1,0,1]

```

 **Example 2:** 

```
Input: nums = [0,0,0,0,0], goal = 0
Output: 15

```

 

 **Constraints:** 

- `1 <= nums.length <= 3 * 104`
- `nums[i]` is either `0` or `1`.
- `0 <= goal <= nums.length`

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 99.98%)  
**Memory:** 50.8 MB (beats 23.54%)  
**Submitted:** 2027-01-01T14:38:43.128Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/binary-subarrays-with-sum/)