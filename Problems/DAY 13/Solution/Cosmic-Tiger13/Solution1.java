/*
Time Complexity: O(n * 2^n)
Space Complexity : O(2^n).

Use bitmask DP over subsets mask of 1..n, where pos = Integer.bitCount(mask) + 1 is the next 1-based slot to fill. Precompute valid[pos] as a bitmask of values
divisible by pos or dividing pos so only legal candidates are considered. In each state, iterate over set bits of valid[pos] & ~mask using bit & -bit and push
dp[mask] into dp[mask | bit]. Return dp[(1 << n) - 1] as the total number of valid arrangements.
*/

import java.util.*;

class Solution
{
    public int countArrangement(int n)
    {
        int valid[]=new int[n+1];
        for(int pos=1;pos<=n;pos++)
        {
            int mask=0;
            for(int val=1;val<=n;val++)
            {
                if(val%pos==0||pos%val==0)
                {
                    mask|=(1<<(val-1));
                }
            }
            valid[pos]=mask;
        }

        int fullMask=(1<<n)-1;
        int dp[]=new int[1<<n];
        dp[0]=1;

        for(int mask=0;mask<fullMask;mask++)
        {
            int cur=dp[mask];
            if(cur==0)
            {
                continue;
            }
            int pos=Integer.bitCount(mask)+1;
            int avail=valid[pos]&(~mask);

            while(avail!=0)
            {
                int bit=avail&-avail;
                dp[mask|bit]+=cur;
                avail^=bit;
            }
        }

        return dp[fullMask];
    }
}
