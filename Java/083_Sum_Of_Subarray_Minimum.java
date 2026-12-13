class Solution {
    public static int[] pse(int[] arr){
        int n=arr.length;
        Stack<Integer> st=new Stack<>();
        int[] psee=new int[n];
        for(int i=0;i<n;i++){
            while(!st.isEmpty()&& arr[st.peek()]>arr[i]){
                st.pop();
            }
            psee[i]=st.isEmpty()?-1:st.peek();
            st.push(i);
        }
        return psee;
    }
    public static int[] nse(int[] arr){
        Stack<Integer> st=new Stack<>();
        int n=arr.length;
        int[] nse=new int[n];
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i])st.pop();
            nse[i]=st.isEmpty()?n:st.peek();
            st.push(i);
        }
        return nse;
    }
    public int sumSubarrayMins(int[] arr) {
        int n=arr.length;
        int[] nse=nse(arr);
        int[] pse=pse(arr);
        int mod=1000000007;
        long total=0;
        for(int i=0;i<n;i++){
            int left=i-pse[i];
            int right=nse[i]-i;
            total=(total+(1L*left*right*arr[i]))%mod;
        }
        return (int)total;
    }
}