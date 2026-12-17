class Solution {
    public int maxArea(int[] arr) {
        int l=0;
        int r=arr.length-1;
        int area=Integer.MIN_VALUE;
        while(l<r){
            int h=Math.min(arr[r],arr[l]);
            area=Math.max(area,(r-l)*h);
           while( l<r &&  h>= arr[l])
        {
        l++;
        }
        while( l<r &&  h>= arr[r]){
        r--;
        }
        }
        return area;
    }
}