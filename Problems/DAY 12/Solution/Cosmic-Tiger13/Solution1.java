/*
Time Complexity: O(n + m)
Space Complexity: O(n + m)

Compute a topological order with Kahn's algorithm, set ways[1] = 1, and for each u in topological order push (ways[u]) to every outgoing neighbor v (ways[v] = 
(ways[v] + ways[u]) % MOD). Using flat CSR arrays (head, to, next) and FastScanner avoids allocation overhead and input TLE on n <= 10^5, m <= 2* 10^5 .

*/

import java.util.*;
import java.io.*;

public class Main
{
    static final int MOD = 1000000007;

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
    }

    public static void main(String args[]) throws Exception
    {
        FastScanner sc=new FastScanner();
        int n=sc.nextInt();
        int m=sc.nextInt();

        int head[]=new int[n+1];
        Arrays.fill(head,-1);
        int to[]=new int[m];
        int next[]=new int[m];
        int indegree[]=new int[n+1];
        int edgeIdx=0;

        for(int i=0;i<m;i++)
        {
            int a=sc.nextInt();
            int b=sc.nextInt();
            to[edgeIdx]=b;
            next[edgeIdx]=head[a];
            head[a]=edgeIdx++;
            indegree[b]++;
        }

        int q[]=new int[n];
        int qHead=0,qTail=0;

        for(int i=1;i<=n;i++)
        {
            if(indegree[i]==0)
            {
                q[qTail++]=i;
            }
        }

        long ways[]=new long[n+1];
        ways[1]=1;

        while(qHead<qTail)
        {
            int u=q[qHead++];
            long wu=ways[u];

            for(int e=head[u];e!=-1;e=next[e])
            {
                int v=to[e];
                if(wu!=0)
                {
                    ways[v]=(ways[v]+wu)%MOD;
                }
                indegree[v]--;
                if(indegree[v]==0)
                {
                    q[qTail++]=v;
                }
            }
        }

        System.out.println(ways[n]%MOD);
    }
}
