class Solution {
    public static int atmost(int[] nums,int k){
        if(k<0){
            return 0;
        }
        int l=0,r=0;
        int sum=0,cnt=0;
        int n=nums.length;
        while(r<n){
            sum+=nums[r];
            while(sum>k){
                sum-=nums[l];
                l++;
            }
            cnt+=r-l+1;
            r++;
        }
        return cnt;
    }
    public int numSubarraysWithSum(int[] nums, int goal) {
        int res=atmost(nums,goal)-atmost(nums,
        
        
        goal-1);
        return res;
    }
}