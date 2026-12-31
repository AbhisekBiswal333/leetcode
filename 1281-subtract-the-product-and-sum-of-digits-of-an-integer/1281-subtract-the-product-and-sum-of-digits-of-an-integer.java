class Solution {
    public int subtractProductAndSum(int n) {
        int target=digitSum(n);
        return target;
    }
     public int digitSum(int num){
        int d=0;
        int sum=0;
        int product=1;
        while(num!=0){
            d=num%10;
            sum=sum+d;
            product=product*d;
            num=num/10;
        }
        return product-sum;
    }

}