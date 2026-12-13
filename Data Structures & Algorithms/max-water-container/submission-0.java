class Solution {
    public int maxArea(int[] heights) {
        int left =0;
        int right = heights.length-1;
        int max=0;
        while (left<right){
            int w = right-left;
            int ch= Math.min(heights[left],heights[right]);
            int cm= w*ch;
            max= Math.max(max,cm);

            if (heights[left]<heights[right]){
                left++;

            }
            else {
                right--;
            }
        }
        return max;
        
    }
}
