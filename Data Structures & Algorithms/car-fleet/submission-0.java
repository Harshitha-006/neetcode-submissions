class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n=position.length;
        double time[]=new double[target+1];
        for(int i=0;i<n;i++) {
            time[position[i]]=(double)(target-position[i])/speed[i];
        }
        double maxtime=0;
        int fleets=0;
        for(int i=target-1;i>=0;i--) {
            if(time[i]==0) continue;
            if(time[i]>maxtime) {
                maxtime=time[i];
                fleets++;
            }
        }
        return fleets;
    }
}
