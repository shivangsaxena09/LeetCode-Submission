class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();

        for (String word : words) {
            sb.append(word);
            if (sb.length() > n) {
                return false;
            }
            if (sb.length() == n) {
                return sb.toString().equals(s);
            }
            if (!s.startsWith(sb.toString())) {
                return false;
            }
        }

        return false;
    }
}