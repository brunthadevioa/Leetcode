class Solution {
    public int trap(int[] height) {

        int n = height.length;

        int l = 0,r = n-1;

        int lm = 0,rm = 0, w=0;

        for(int i=0;i<n;i++)
        {
            while(l<=r)
            {
                if(height[l]<=height[r])
                {
                    if(lm<=height[l])
                    {
                        lm = height[l];
                    }
                    else
                    {
                        w += lm - height[l];
                    }

                    l++;
                }

                else
                {
                    if(rm<=height[r])
                    {
                        rm = height[r];
                    }
                    else
                    {
                        w += rm - height[r];
                    }

                    r--;
                }
            }
        }

        return w;
        
    }
}