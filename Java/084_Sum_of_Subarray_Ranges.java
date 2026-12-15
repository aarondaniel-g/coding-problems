class Solution {
    static int n;
    public static int[] findpse(int[] nums){
        int[] pse=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty()&& nums[st.peek()]>nums[i]){
                st.pop();
            }
            pse[i]=st.isEmpty()?-1:st.peek();
            st.push(i);
        }
        return pse;
    }
    public static int[] findnse(int[] nums){
        int[] nse=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && nums[st.peek()]>=nums[i])st.pop();
            nse[i]=st.isEmpty()?n:st.peek();
            st.push(i);
        }
        return nse;
    }
    public static int[] findpge(int[] nums){
        int[] pge=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty()&& nums[st.peek()]<nums[i])st.pop();
            pge[i]=st.isEmpty()?-1:st.peek();
            st.push(i);
        }
        return pge;
    }

    public static int[] findnge(int[] nums){
        int[] nge=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && nums[st.peek()]<=nums[i])st.pop();
            nge[i]=st.isEmpty()?n:st.peek();
            st.push(i);
        }
        return nge;
    }

    public long subArrayRanges(int[] nums) {
        
        n=nums.length;
        long min=0;
        long max=0;
        int[] pse=findpse(nums);
        int[] nse=findnse(nums);
        int[] pge=findpge(nums);
        int[] nge=findnge(nums);

        for(int i=0;i<n;i++){
            int leftmin=i-pse[i];
            int rightmin=nse[i]-i;
            
            int leftmax=i-pge[i];
            int rightmax=nge[i]-i;
            min+=(1L*rightmin*leftmin*nums[i]);
            max+=(1L*rightmax*leftmax*nums[i]);
        }
        return max-min;
    }
}