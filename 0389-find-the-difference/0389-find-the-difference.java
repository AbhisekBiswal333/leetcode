class Solution {
    public char findTheDifference(String s, String t) {
      char count[]=new char[26];
      for(char ch:t.toCharArray()){
        count[ch-'a']++;
      }
      for(char ch:s.toCharArray()){
        count[ch-'a']--;
      }
      for(int i=0;i<count.length;i++){
        if(count[i]==1){
            return (char)(i+'a');
        }
      }
      return ' ';
    }
}