class Solution {
    public static int lhist(int[] arr){
        Stack<Integer> st=new Stack<>();
        int n=arr.length;
        int max=0;
        for(int i=0;i<arr.length;i++){
            while(!st.isEmpty()&& arr[st.peek()]>arr[i]){
                int nse=i;
                int h=st.peek();
                st.pop();
                int pse=st.isEmpty()?-1:st.peek();
                int area=arr[h]*(nse-pse-1);
                max=Math.max(area,max);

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
    public int maximalRectangle(char[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int max=0;
        int[][] psum=new int[n][m];
        for(int i=0;i<m;i++){
            int sum=0;
            for(int j=0;j<n;j++){
                sum+=matrix[j][i]-'0';
                if(matrix[j][i]=='0'){
                    sum=0;
                }
                psum[j][i]=sum;
            }
        }
        for(int i=0;i<n;i++){
            max=Math.max(max,lhist(psum[i]));
        }
        return max;
    }
}