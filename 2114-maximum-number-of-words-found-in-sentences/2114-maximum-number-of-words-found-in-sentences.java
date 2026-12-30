class Solution {
    public int mostWordsFound(String[] sentences) {
        int maxi = 0;
        for (String sentence : sentences) {
            int spaces = 0;
            for (int i = 0; i < sentence.length(); i++) {
                if (sentence.charAt(i) == ' ') {
                    spaces++;
                }
            }
            maxi = Math.max(maxi, spaces + 1);
        }
        return maxi;
    }
}
