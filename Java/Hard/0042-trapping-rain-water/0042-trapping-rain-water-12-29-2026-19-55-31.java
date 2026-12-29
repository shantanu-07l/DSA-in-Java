class Solution {
    public int trap(int[] height) {
        //O(n)  //O(1)
        int left = 0;
        int right = height.length-1;
        int leftMax=0;
        int rightMax=0;
        int water = 0;
        while (left<=right){
            if (leftMax<rightMax){
                if (height[left]>=leftMax)
                    leftMax=height[left];
                else
                    water+=leftMax-height[left];
                left++;
            }
            else {
                if (height[right]>=rightMax)
                    rightMax=height[right];
                else
                    water+=rightMax-height[right];
                right--;
            }
        }
        return water;

        //O(n)  O(n)
        // int n=height.length;
        // int leftMax[]=new int[n];
        // int rightMax[]=new int[n];

        // int max=0;
        // for(int i=0;i<n;i++){
        //     if(height[i]>max){
        //         max=height[i];
        //         leftMax[i]=max;
        //     }else{
        //         leftMax[i]=max;
        //     }
        // }
        // max=0;
        // for(int i=n-1;i>=0;i--){
        //     if(height[i] > max){
        //         max=height[i];
        //         rightMax[i]=max;
        //     }else{
        //         rightMax[i]=max;
        //     }
        // }
        // int trapWater=0;
        // for(int i=0;i<height.length;i++){
        //     int waterLevel=Math.min(leftMax[i],rightMax[i]);
        //     trapWater+=(waterLevel - height[i]);
            
        // }
        // return trapWater;
    }
}