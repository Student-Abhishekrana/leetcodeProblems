class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);

        StringBuilder res = new StringBuilder();

        int first = 0;
        int last = 0;
        String first_String = strs[0];
        String last_String = strs[strs.length - 1];

        while (first < first_String.length() && last < last_String.length()) {

            if (first_String.charAt(first) != last_String.charAt(last)) {
                return res.toString();
            }

            res.append(first_String.charAt(first));
            first++;
            last++;
        }
        return res.toString();
    }
}