class Solution {
    public int majorityElement(int[] nums) {
        
        HashMap<Integer,Integer>map=new HashMap<>();
        int res=0,maxcnt=0;

        for(int i=0;i<nums.length;i++)
        {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        for(int i:map.keySet())
        {
            if(map.get(i)>maxcnt)
            {
                res=i;
                maxcnt=map.get(i);
            }
        }
        return res;
        
       // Arrays.sort(nums);
       // return nums[nums.length/2];
    }
}