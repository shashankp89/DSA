class Solution {
    public long subArrayRanges(int[] nums) {
        
        int n = nums.length;
        long sumMin = 0;
        long sumMax = 0;
        
        Stack<Integer> st = new Stack<>();
        int[] leftMin = new int[n];
        int[] rightMin = new int[n];
        
        for(int i=0; i<n; i++){
            while(!st.isEmpty() && nums[st.peek()] >= nums[i]){
                st.pop();
            }
            if(st.isEmpty()){
                leftMin[i] = i + 1;
            }else{
                leftMin[i] = i - st.peek();
            }
            st.push(i);
        }
        
        st.clear();
        
        for(int i=n-1; i>=0; i--){
            while(!st.isEmpty() && nums[st.peek()] > nums[i]){
                st.pop();
            }
            if(st.isEmpty()){
                rightMin[i] = n - i;
            }else{
                rightMin[i] = st.peek() - i;
            }
            st.push(i);
        }
        
        for(int i=0; i<n; i++){
            sumMin += (long)nums[i] * leftMin[i] * rightMin[i];
        }
        
        st.clear();
        int[] leftMax = new int[n];
        int[] rightMax = new int[n];
        
        for(int i=0; i<n; i++){
            while(!st.isEmpty() && nums[st.peek()] <= nums[i]){
                st.pop();
            }
            if(st.isEmpty()){
                leftMax[i] = i + 1;
            }else{
                leftMax[i] = i - st.peek();
            }
            st.push(i);
        }
        
        st.clear();
        
        for(int i=n-1; i>=0; i--){
            while(!st.isEmpty() && nums[st.peek()] < nums[i]){
                st.pop();
            }
            if(st.isEmpty()){
                rightMax[i] = n - i;
            }else{
                rightMax[i] = st.peek() - i;
            }
            st.push(i);
        }
        
        for(int i=0; i<n; i++){
            sumMax += (long)nums[i] * leftMax[i] * rightMax[i];
        }
        
        return sumMax - sumMin;
    }
}