class Solution {
    public int countSegments(String s) {
        int count=0;
        if(s.equals("")){
            return 0;
        }
        String nums[]=s.split(" ");
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=""){
                count++;
            }
        }
        return count;
    }
}