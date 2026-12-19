class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder(s);

        for (int i = 0;i < words.length;i++){
            if (!sb.toString().startsWith(words[i])) return false;

            sb.delete(0, words[i].length());

            if (sb.length() == 0) {
                return true;
            }
        }

        return false;
    }
}