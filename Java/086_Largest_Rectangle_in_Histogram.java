class Solution {
    public int largestRectangleArea(int[] arr) {
        int n=arr.length;
        int max=0;
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty()&& arr[st.peek()]>=arr[i]){
                int height=st.peek();
                int nse=i;
                st.pop();
                int pse=st.isEmpty()?-1:st.peek();
                int area=arr[height]*(nse-pse-1);
                max=Math.max(max,area);
            }
            st.push(i);
        }
        while(!st.isEmpty()){
            int nse=n;
            int h=st.peek();
            st.pop();
            int pse=st.isEmpty()?-1:st.peek();
            int area=arr[h]*(nse-pse-1);
            max=Math.max(area,max);
            
        }
        return max;
    }
}