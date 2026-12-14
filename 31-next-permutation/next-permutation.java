class Solution {
    public void nextPermutation(int[] a) {

        int n = a.length;

        int i = n-2;

        while(i>=0 && a[i]>=a[i+1])
        {
            i--;
        }

        if(i>=0)
        {
            int j = n-1;

            while(a[j]<=a[i])
            {
                j--;
            }

            int t = a[i];

            a[i] = a[j];

            a[j] = t;

        }

        int l = i+1, r = n-1;

        while(l<r)
        {
            int t = a[l];

            a[l] = a[r];

            a[r] = t;

            l++;

            r--;
        }

        for(int x : a)
        {
            System.out.print(x+" ");
        }
        
    }
}