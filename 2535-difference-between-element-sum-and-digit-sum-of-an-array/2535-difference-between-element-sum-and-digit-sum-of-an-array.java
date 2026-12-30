class Solution {
    public int differenceOfSum(int[] nums) {
        if(nums.length>2000){
            return -1;
        }
        int ElementSum=0;
        int digitsum=0;
        for(int i=0;i<nums.length;i++){
             ElementSum=ElementSum+nums[i];
             digitsum=digitsum+digitSum(nums[i]);
        }
        return Math.abs(ElementSum-digitsum);
        
    }
    public int digitSum(int num){
        int d=0;
        int sum=0;
        while(num!=0){
            d=num%10;
            sum=sum+d;
            num=num/10;
        }
        return sum;
    }
}