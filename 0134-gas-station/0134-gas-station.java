class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
       int totalGas =0;
       int totalcost =0;

       for(int i=0;i<gas.length; i++){
        totalGas+=gas[i];
        totalcost+=cost[i];
       }

       if(totalGas<totalcost){
        return -1;
       }

        int start =0;
        int curr_gas =0;

       for(int i=0;i<gas.length;i++){
        curr_gas +=gas[i]-cost[i];
        if(curr_gas<0){
            curr_gas=0;
            start=i+1;
        }
       }
       return start;
    }
}