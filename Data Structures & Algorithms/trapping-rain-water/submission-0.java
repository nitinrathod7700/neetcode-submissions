class Solution {
    public int trap(int[] height) {
       int[] leftMax = new int[height.length];
       int[] rightMax = new int[height.length];

       leftMax[0] = 0;
       for(int i=1; i<leftMax.length; i++){
        leftMax[i] = Math.max(leftMax[i-1], height[i-1]);
       }

       rightMax[height.length-1] = 0;
       for(int i=height.length-2; i>=0; i--){
        rightMax[i] = Math.max(rightMax[i+1], height[i+1]);
       }

       int waterCapacity = 0;
       for(int i=0; i<height.length; i++){
        int minimumHeight = Math.min(leftMax[i],rightMax[i]);
        if(minimumHeight - height[i] > 0){
            waterCapacity += minimumHeight - height[i];
        }
       }

       return waterCapacity;
    }
}
