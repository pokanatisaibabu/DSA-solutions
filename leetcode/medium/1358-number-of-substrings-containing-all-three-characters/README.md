# Number of Substrings Containing All Three Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s` consisting only of characters *a*, *b* and *c*.

Return the number of substrings containing **at least**  one occurrence of all these characters *a*, *b* and *c*.

 

Original
Java
 **Example 1:** 

```
Input: s = "abcabc"
Output: 10
Explanation: The substrings containing at least one occurrence of the characters a, b and c are "abc", "abca", "abcab", "abcabc", "bca", "bcab", "bcabc", "cab", "cabc" and "abc" (again). 

```

 **Example 2:** 

```
Input: s = "aaacb"
Output: 3
Explanation: The substrings containing at least one occurrence of the characters a, b and c are "aaacb", "aacb" and "acb". 

```

 **Example 3:** 

```
Input: s = "abc"
Output: 1

```

 

 **Constraints:** 

- `3 <= s.length <= 5 x 104`
- `s` only consists of `'a'`, `'b'` or `'c'` characters.

## Solution

**Language:** Java  
**Runtime:** 40 ms (beats 13.62%)  
**Memory:** 47.4 MB (beats 6.25%)  
**Submitted:** 2027-01-02T13:07:47.869Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/)