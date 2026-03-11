int maxSubArray(int* nums, int numsSize) {
    int currSum=0,maxSum=nums[0];
    for(int i=0;i<numsSize;i++){
        currSum=currSum+nums[i];
        if(currSum>maxSum) maxSum=currSum;
        if(currSum<0) currSum=0;
    }
    return maxSum;
}
//kaden's Algorithm