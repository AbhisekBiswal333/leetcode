class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs==null || strs.length==0){
            return new ArrayList<>();
        }
        Map<String,List<String>> frequencyMap = new HashMap<>();
        for(String str:strs){
            String frequencyString = getFrequencyString(str);
            if(frequencyMap.containsKey(frequencyString)){
                frequencyMap.get(frequencyString).add(str);
            }else{
                List<String> strList = new ArrayList<>();
                strList.add(str);
                frequencyMap.put(frequencyString,strList);
            }
        }
        return new ArrayList<>(frequencyMap.values());
    }
    private String getFrequencyString(String str){
        int freq[]= new int[26];
        for(char ch:str.toCharArray()){
            freq[ch-'a']++;
        }
       StringBuilder sb = new StringBuilder();
       char c='a';
       for(int i:freq){
         sb.append(c);
         sb.append(i);
         c++;
       }
       return sb.toString();
    }
}