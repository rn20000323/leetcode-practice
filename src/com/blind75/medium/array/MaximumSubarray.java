package com.blind75.medium.array;

/*
Given an integer array nums, find the subarray with the largest sum, and return its sum.
Example 1:
Input: nums = [-2,1,-3,4,-1,2,1,-5,4]
Output: 6
Explanation: The subarray [4,-1,2,1] has the largest sum 6.
 */
public class MaximumSubarray {

    int maxSubArray(int[] nums) {
        if(nums.length==1) return nums[0];
        int sum=nums[0];
        int maxSum=sum;
        for(int i=1;i<nums.length;i++){
            sum+=nums[i];
            if(sum>maxSum) maxSum=sum;
            if(sum<nums[i]) {
                sum=nums[i];
                if(sum>maxSum) maxSum=sum;
            }
        }
        return maxSum;
    }

    //Brute force approach -- pending work
    int divideAndConquer(int[] nums){
        return divideAndConquer(nums, 0, nums.length-1);
    }

    int divideAndConquer(int[] nums, int left, int right){
        if(left==right) return nums[left];
        int sum=nums[left];
        int maxSum=Integer.MIN_VALUE;
        for(int i=left+1; i<=right; i++){
            sum+=nums[i];
            if(maxSum<sum) maxSum = sum;
        }
        return Math.max(sum, Math.max(divideAndConquer(nums, left, (right+left)/2),
                divideAndConquer(nums, ((right+left)/2)+1, right)));
    }

    public static void main(String[] args) {
        MaximumSubarray maximumSubarray = new MaximumSubarray();
        System.out.println(maximumSubarray.divideAndConquer(new int[]{-2,1,-3,4,-1,2,1,-5,4}));
    }

}
