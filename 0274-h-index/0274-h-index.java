class Solution {
    public int hIndex(int[] citations) {
        Arrays.sort(citations);
        int n = citations.length;
      
        int i=0;
        while (i<n) {
            int h_index = n-i;
            if (citations[i] >= h_index) {
                return h_index;
            }
            i++;
        }
        return 0;
    }
}