class Solution {
    public int sumOfMultiples(int n) {
        int nums[]= new int[n+1];
        for(int i=1;i<=n;i++){
            nums[i]=i;
        }
        int sum=0;
        for(int i=0;i<nums.length;i++){
            int number = nums[i];
            if(number%3==0){
                sum=sum+number;
            }else if(number%5==0){
                sum=sum+number;
            }else if(number %7==0){
                sum=sum+number;
            }
        }
        return sum;
    }
}