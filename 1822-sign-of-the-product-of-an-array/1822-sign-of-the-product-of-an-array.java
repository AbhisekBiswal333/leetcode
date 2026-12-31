class Solution {
    public int arraySign(int[] nums) {
        int product=1;
        for(int i=0;i<nums.length;i++){
            if (nums[i] == 0) {
                return 0;
            }
            else if (nums[i] < 0) {
                product = product * -1;
            }
        }
        int sign=signFunc(product);
        return sign;
    }
    public int signFunc(int x){
        if(x>0){
          return 1;
        }else if(x<0){
            return -1;
        }
        return 0;
    }
}