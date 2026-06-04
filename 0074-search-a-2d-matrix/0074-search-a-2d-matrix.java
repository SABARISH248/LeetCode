class Solution {
    public boolean searchMatrix(int[][] arr, int t) {
        int n= arr.length, m=arr[0].length;

        int l=0,h=n-1,row=0;

        while(l<=h){
            int mid = (l+h)/2;

            if(t>= arr[mid][0] && t<= arr[mid][m-1]){
                row = mid;
                break;
            }
            else if(t<arr[mid][0])  h=mid-1;
            else l=mid+1;
        }

        int low =0 ,high =m-1;

        while(low<=high){
            int mid = (low+high)/2;

            if(arr[row][mid]==t)   return true;
            else if(arr[row][mid]<t)  low = mid +1;
            else  high = mid-1;
        }
        return false;
    }
}