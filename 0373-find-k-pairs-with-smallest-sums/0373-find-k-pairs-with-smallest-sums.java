class Solution {
    public class Node implements Comparable<Node> {
        int idx1;
        int idx2;
        int sum;

        public Node(int idx1, int idx2, int sum) {
            this.idx1 = idx1;
            this.idx2 = idx2;
            this.sum = sum;
        }

        @Override
        public int compareTo(Node alter) {
            return Integer.compare(this.sum, alter.sum);
        }
    }

    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {

        List<List<Integer>> res = new ArrayList<>();
        if (nums1.length <= 0 && nums2.length <= 0 && k < 0) {
            return res;
        }
        PriorityQueue<Node> pq = new PriorityQueue<>();

        for (int i = 0; i < Math.min(nums1.length, k); i++) {
            pq.offer(new Node(i, 0, nums1[i] + nums2[0]));
        }

        while (!pq.isEmpty() && k > 0) {
            Node curr = pq.poll();
            List<Integer> list = new ArrayList<>();
            list.add(nums1[curr.idx1]);
            list.add(nums2[curr.idx2]);
            res.add(list);

            if (curr.idx2 + 1 < nums2.length) {
                pq.offer(new Node(curr.idx1, curr.idx2 + 1, nums1[curr.idx1] + nums2[curr.idx2 + 1]));
            }
            k--;

        }
        return res;
    }
}