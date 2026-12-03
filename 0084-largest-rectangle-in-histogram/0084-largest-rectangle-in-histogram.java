class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        Deque<Integer> st = new ArrayDeque<>();
        int maxArea = 0;
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && heights[st.peek()]>heights[i]){
                int index_popped = st.pop();
                int nse = i;
                int pse = st.isEmpty()? -1:st.peek();
                maxArea = Math.max(maxArea, heights[index_popped] * (nse-pse-1));
            }
            st.push(i);
        }
        while(!st.isEmpty()){
            int index_popped = st.pop();
            int nse = n;
            int pse = st.isEmpty()? -1:st.peek();
            maxArea = Math.max(maxArea, heights[index_popped] * (nse-pse-1));
        }
        return maxArea;
    }
}