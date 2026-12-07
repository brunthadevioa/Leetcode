class Solution {
    public int maxArea(int[] height) {

        int n = height.length;

        int left = 0, right = n-1;

        int max = 0;

        for(int i=0;i<n;i++)
        {
            while(left<right)
            {

                int h = Math.min(height[left],height[right]);

                int w = right - left;

                int water = w*h;

                max = Math.max(max,water);

                if(height[left]<height[right])
                {
                    left++;
                }

                else
                {
                    right--;
                }

            }
        }
        
        return max;
    }
}
