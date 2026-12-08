class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        Arrays.sort(piles);
        int max=Integer.MIN_VALUE;
        for(int val:piles)
        {
            if(val>max)
            {
                max=val;
            }
        }

        int l=1;
        int r=max;
        int res=r;
        while(r>=l)
        {
            int mid=(l+r)/2;
            long ans=0;
            for(int val:piles)
            {
                ans=ans+(long)Math.ceil((double)val/mid);
            }

            if(ans<=h)
            {
                res=mid;
                r=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return res;
    }
}
