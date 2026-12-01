class Solution {
    public static int atmost(int[] nums,int k){
        int l=0;
        int r=0;
        int n=nums.length;
        int cnt=0;
        HashMap<Integer,Integer>mpp=new HashMap<>();
        while(r<n){
            mpp.put(nums[r],mpp.getOrDefault(nums[r],0)+1);
            while(mpp.size()>k){
                mpp.put(nums[l],mpp.get(nums[l])-1);
                if(mpp.get(nums[l])==0){
                    mpp.remove(nums[l]);
                }
                l++;
            }
            cnt+=r-l+1;
            r++;
        }
        return cnt;
    }
    public int subarraysWithKDistinct(int[] nums, int k) {
        int res=atmost(nums,k)-atmost(nums,k-1);
        return res;
        
    }
}