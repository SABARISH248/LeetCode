class Solution {
    public boolean canMakeArithmeticProgression(int[] arr) {
       Arrays.sort(arr);
       int n=arr.length;
       for(int i=1;i<n-1;i++){
            int diff1=Math.abs(arr[i-1]-arr[i]);
            int diff2=Math.abs(arr[i]-arr[i+1]);
            if(diff1!=diff2) return false;
       } 
       return true;
    }
}