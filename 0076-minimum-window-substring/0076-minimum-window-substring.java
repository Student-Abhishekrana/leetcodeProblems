class Solution {
    public String minWindow(String s, String t) {
        if (t.length() > s.length()) {
            return "";
        }

        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int count = t.length();
        int left = 0;
        String res = "";
        int minLength = Integer.MAX_VALUE;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            if (map.containsKey(ch)) {

                if (map.get(ch) > 0) {
                    count--;
                }
                map.put(ch, map.getOrDefault(ch, 0) - 1);
            }

            while (count == 0) {

                if (minLength > right - left + 1) {
                    minLength =right-left+1;
                    res = s.substring(left, right+1);
                }

                char leftchar = s.charAt(left);
                if(map.containsKey(leftchar)){
                    map.put(leftchar,map.getOrDefault(leftchar,0)+1);
                    if(map.get(leftchar)>0){
                        count++;
                    }
                }

                left++;

            }
        }
        return res;

    }
}