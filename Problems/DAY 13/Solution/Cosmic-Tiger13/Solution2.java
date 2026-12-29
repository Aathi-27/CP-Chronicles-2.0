/*
Time Complexity: O(n * 2^n)
Space Complexity : O(2^n)

0/1 knapsack fails because x <= 10^9 is too large and you must partition everyone into rides, not pick one subset. Bitmask DP over mask tracks
(rides[mask], lastWeight[mask]), either adding person i to the current ride if lastWeight + w[i] <= x or opening a new ride (rides + 1, w[i]), keeping the
lexicographically smallest pair.
*/

import java.util.*;
import java.io.*;

public class Main
{
    static class FastScanner
    {
        private final byte[] buffer=new byte[1<<16];
        private int ptr=0,len=0;
        private final InputStream in=System.in;

        private int readByte() throws IOException
        {
            if(ptr>=len)
            {
                len=in.read(buffer);
                ptr=0;
                if(len<=0)
                {
                    return -1;
                }
            }
            return buffer[ptr++];
        }

        int nextInt() throws IOException
        {
            int c=readByte();
            while(c<=' ')
            {
                if(c==-1)
                {
                    return -1;
                }
                c=readByte();
            }
            int sign=1;
            if(c=='-')
            {
                sign=-1;
                c=readByte();
            }
            int val=0;
            while(c>' ')
            {
                val=val*10+(c-'0');
                c=readByte();
            }
            return val*sign;
        }

        long nextLong() throws IOException
        {
            int c=readByte();
            while(c<=' ')
            {
                if(c==-1)
                {
                    return -1;
                }
                c=readByte();
            }
            long sign=1;
            if(c=='-')
            {
                sign=-1;
                c=readByte();
            }
            long val=0;
            while(c>' ')
            {
                val=val*10+(c-'0');
                c=readByte();
            }
            return val*sign;
        }
    }

    public static void main(String args[]) throws Exception
    {
        FastScanner sc=new FastScanner();
        int n=sc.nextInt();
        long x=sc.nextLong();

        long w[]=new long[n];
        for(int i=0;i<n;i++)
        {
            w[i]=sc.nextLong();
        }

        int size=1<<n;
        int rides[]=new int[size];
        long lastWeight[]=new long[size];

        Arrays.fill(rides,n+1);
        rides[0]=1;
        lastWeight[0]=0;

        for(int mask=0;mask<size;mask++)
        {
            int curRides=rides[mask];
            long curWeight=lastWeight[mask];
            if(curRides>n)
            {
                continue;
            }

            for(int i=0;i<n;i++)
            {
                int bit=1<<i;
                if((mask&bit)!=0)
                {
                    continue;
                }

                int nextMask=mask|bit;
                int nextRides;
                long nextWeight;

                if(curWeight+w[i]<=x)
                {
                    nextRides=curRides;
                    nextWeight=curWeight+w[i];
                }
                else
                {
                    nextRides=curRides+1;
                    nextWeight=w[i];
                }

                if(nextRides<rides[nextMask]||(nextRides==rides[nextMask]&&nextWeight<lastWeight[nextMask]))
                {
                    rides[nextMask]=nextRides;
                    lastWeight[nextMask]=nextWeight;
                }
            }
        }

        System.out.println(rides[size-1]);
    }
}
