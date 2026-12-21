class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);

        String first_String = strs[0];
        String last_String = strs[strs.length - 1];

        int curr = 0;
        int min_length = Math.min(first_String.length(), last_String.length());

        while (curr < min_length && first_String.charAt(curr) == last_String.charAt(curr)) {
            curr++;
        }
        return first_String.substring(0, curr);
    }
}