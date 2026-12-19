class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) {
            return "";
        }

        int[] freq = new int[128];
        for (char c : t.toCharArray()) {
            freq[c]++;
        }

        int left = 0;
        int minLength = Integer.MAX_VALUE;
        int count = t.length();
        int start = 0;

        for (int right = 0; right < s.length(); right++) {
            int ch = s.charAt(right);

            if (freq[ch] > 0) {
                count--;
            }
            freq[ch]--;

            while (count == 0) {
                if (minLength > right - left + 1) {
                    minLength = right - left + 1;
                    start = left;
                }

                char leftchar = s.charAt(left);
                freq[leftchar]++;

                if (freq[leftchar] > 0) {
                    count++;
                }
                left++;
            }
        }
        if (minLength == Integer.MAX_VALUE) {
            return "";
        }
        return s.substring(start, start + minLength);
    }
}