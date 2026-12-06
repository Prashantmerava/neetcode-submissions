class Solution {
    public int hammingWeight(int n) {
        int []ans=new int[32];
        int i=0,cnt=0;
        while(n>0)
        {
            ans[i]=n%2;
            n=n/2;

            if(ans[i]==1)
            {
                cnt++;
            }
        }
        return cnt;
    }
}
