class Solution {
   
    public boolean isBipartite(int[][] graph) {
        int[] colors =new int[graph.length];
        Arrays.fill(colors,-1);

        for(int curr=0; curr<colors.length; curr++){
            if(colors[curr]==-1){
                if(!bfs(graph,colors,curr)){
                    return false;
                }
            }
        }
        return true;
    }
    private static boolean bfs(int[][] graph, int[] colors,int start){

        Queue<Integer> q =new LinkedList<>();
        q.offer(start);
        colors[start]=0;

        while(!q.isEmpty()){
            int curr =q.poll();

            for(int neighbour : graph[curr]){
                if(colors[neighbour]== -1){
                    q.offer(neighbour);
                    colors[neighbour]=1-colors[curr];
                }else if(colors[neighbour]==colors[curr]){
                    return false;
                }
            }
        }
        return true;

    }
}