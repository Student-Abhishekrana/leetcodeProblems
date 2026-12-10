class Solution {

    public class Edge {
        int src;
        int dest;

        public Edge(int src, int dest) {
            this.src = src;
            this.dest = dest;
        }

    }

    public static boolean isBipartite(int[][] graph) {
        int[] color = new int[graph.length];

        Arrays.fill(color, -1);

        for (int i = 0; i < color.length; i++) {
            if (color[i] == -1) {
                if (!bfsCheck(color, i, graph)) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean bfsCheck(int []color, int start, int[][] graph){
        Queue<Integer> q =new LinkedList<>();

        q.offer(start);
        color[start]=0;

        while(!q.isEmpty()){
            int curr =q.poll();

            for(int neighbour : graph[curr]){

                if(color[neighbour]==-1){
                    color[neighbour]=1-color[curr];
                    q.add(neighbour);
            }else if(color[neighbour]==color[curr]){
                return false;
            }
            }
        }
        return true;

    }
}