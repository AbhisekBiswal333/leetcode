class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer>set= new HashSet<>();
        for(int n2:nums2){
            set.add(n2);
        }
        ArrayList<Integer>al=new ArrayList<>();
        for(int n1:nums1){
            if(set.contains(n1)){
               al.add(n1);
               set.remove(n1);
            }
        }
        int res[]=new int[al.size()];
        for(int i=0;i<res.length;i++){
            res[i]=al.get(i);
        }
        return res;
    }
}