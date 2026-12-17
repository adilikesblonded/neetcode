class Solution {
    public int trap(int[] height) {
        int l=0,r=height.length-1;

        int leftMax=0;//maximum height encountered from left
        int rightMax=0; // '' right 

        int total=0;

        while(l<r){
            if(height[l] < height[r]){
                if(height[l]>=leftMax){
                    leftMax=height[l];
                }
                else total += leftMax - height[l];
                l++;
            }
            else{
                if(height[r]>=rightMax){
                    rightMax=height[r];
                }
                else total += rightMax - height[r];
                r--;
            }
        }
        return total;
    }
}
