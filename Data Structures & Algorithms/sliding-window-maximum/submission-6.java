class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq = new ArrayDeque<>(); //store indices of elements
        int result[] = new int[nums.length-k+1];
        int idx=0;

        int left=0,right=0; //expand window
        while(right<nums.length){
            while(!dq.isEmpty()  && nums[dq.getLast()] < nums[right]){
                dq.removeLast();
            }
            dq.addLast(right);
            if(left>dq.getFirst()){ //window crossed
                dq.removeFirst();
            }
            if(right+1>=k){
                result[left] = nums[dq.getFirst()];
                left++;
            }
            right++; //expand window
        }
        return result;
    }
}
