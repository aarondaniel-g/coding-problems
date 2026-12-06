class Solution {
    public int sumOfUnique(int[] nums) {
        int[] hash=new int[101];
        for(int i=0;i<nums.length;i++){
            hash[nums[i]]++;
        }
        int tot=0;
        for(int i=0;i<hash.length;i++){
            if(hash[i]==1){
                tot=tot+i;
            }
        }
        return tot;
    }
}