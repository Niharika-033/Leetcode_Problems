class Solution {
    int count=0;
    public int find(int nums[],int tar,int idx,int sum){
        if(idx>=nums.length){
            if(sum==tar){
                count++;
            }
            
                return 0;
            
        }
        return find(nums,tar,idx+1,sum+nums[idx])+find(nums,tar,idx+1,sum-nums[idx]);
    }
    public int findTargetSumWays(int[] nums, int target) {
        find(nums,target,0,0);
        return count;
    }
}