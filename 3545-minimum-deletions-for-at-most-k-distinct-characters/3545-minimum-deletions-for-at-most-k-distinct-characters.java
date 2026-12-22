class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (int i = 0;i < s.length();i++){
            char ch = s.charAt(i);
            freq[ch - 'a']++;
        }

        for (int i = 0;i < k;i++){
            int mx = freq[0];
            int index = 0;

            for (int j = 1;j < freq.length;j++){
                if (freq[j] > mx){
                    mx = freq[j];
                    index = j;
                }
            }

            freq[index] = 0;
        }

        int noOfDeletions = 0;
        for (int i = 0;i < freq.length;i++){
            noOfDeletions += freq[i];
        }

        return noOfDeletions;
    }
}