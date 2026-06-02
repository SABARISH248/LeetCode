class Solution {

    public int f(int arr[],int k){
        int l=0,sum=0,count=0,odd=0;
        for(int r=0;r<arr.length;r++){
            if(arr[r]%2==1) odd++;
            while(odd>k){
                if(arr[l]%2==1) odd--;
                l++;
            }
            count+= (r-l+1);
        }
        return count;
    }
    
    public int numberOfSubarrays(int[] nums, int k) {
        int f1= f(nums,k);
        if(k==0) return 0;
        int f2 = f(nums,k-1);

        return f1-f2;
    }
}