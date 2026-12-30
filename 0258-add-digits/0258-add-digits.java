class Solution {
    public int addDigits(int num) {
     
        while(num>=10){
             num=digitSum(num);
        }
        return num;
        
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