class Solution {
    public int singleNumber(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            int x=nums[i];
            if(map.containsKey(x)){
                map.put(x,map.get(x)+1);
            }
            else{
                map.put(x,1);
            }
        }

        for(int x:map.keySet()){
            if(map.get(x)==1){
                return x;
            }
        }
        return -1;
        
        
    }
}