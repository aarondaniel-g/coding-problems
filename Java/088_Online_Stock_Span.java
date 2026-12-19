class StockSpanner {
    Stack<int[]>st;
    int idx=-1;
    public StockSpanner() {
        st=new Stack<>();
    }
    
    public int next(int price) {
        idx++;
        while(!st.isEmpty()&& st.peek()[0]<=price){
            st.pop();

        }
        int pge=st.isEmpty()?-1:st.peek()[1];
        int val=idx-pge;
        st.push(new int[]{price,idx});
        return val;
    }


}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */