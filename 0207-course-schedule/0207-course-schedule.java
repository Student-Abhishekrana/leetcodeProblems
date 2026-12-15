class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        ArrayList<ArrayList<Integer>> adj =new ArrayList<>();

        for(int i=0; i<numCourses;i++){
            adj.add(new ArrayList<Integer>());
        }

        for(int i=0; i<prerequisites.length; i++){
            int a=prerequisites[i][0];
            int b=prerequisites[i][1];

            adj.get(b).add(a);
        }

        int[] indegree =new int[numCourses];

        for(int i=0;i<numCourses;i++){
            for(int conn: adj.get(i)){
                indegree[conn]++;
            }
        }

        Queue<Integer> q =new LinkedList<>();

        for(int i=0; i<numCourses;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }

        ArrayList<Integer> res =new ArrayList<>();

        while(!q.isEmpty()){
            int curr =q.poll();
            res.add(curr);

            for(int neighbour:adj.get(curr)){
                indegree[neighbour]--;
                if(indegree[neighbour]==0){
                    q.add(neighbour);
                }
            }
        }

        if(res.size()==numCourses){
            return true;
        }
        return false;
        
    }
}