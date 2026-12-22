class Solution {

    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int i : freq) {
            if (i > 0) {
                pq.offer(i);
            }
        }

        int ans = 0;

        while (pq.size() > k) {
            ans += pq.poll();
        }
        return ans;

    }
}