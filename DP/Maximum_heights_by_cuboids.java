class MyComparator implements Comparator<int[]>{
    @Override
    public int compare(int[] a,int[] b){
        if(a[0]!=b[0]){
            return a[0]-b[0];
        }
        if(a[1]!=b[1]){
            return a[1]-b[1];
        }
        return a[2]-b[2];
    }
}
class Solution {
    public static boolean isSafeToPlace(int[] c1,int[] c2){
        if(c1[0]<=c2[0] && c1[1]<=c2[1] && c1[2]<=c2[2]){
            return true;
        }
        return false;
    }
    public static int solveUsingRec(int[][] cuboids,int prev,int curr){
        if(curr>=cuboids.length){
            return 0;
        }
        int include=0;
        if(prev==-1 || isSafeToPlace(cuboids[prev],cuboids[curr])){
            include=cuboids[curr][2]+solveUsingRec(cuboids,curr,curr+1);
        }
        int exclude=0+solveUsingRec(cuboids,prev,curr+1);
        int finalAns=Math.max(include,exclude);
        return finalAns;
    }
    public static int solveUsingMem(int[][] cuboids,int prev,int curr,int[][] dp){
        if(curr>=cuboids.length){
            return 0;
        }
        if(dp[prev+1][curr]!=-1){
            return dp[prev+1][curr];
        }
        int include=0;
        if(prev==-1 || isSafeToPlace(cuboids[prev],cuboids[curr])){
            include=cuboids[curr][2]+solveUsingMem(cuboids,curr,curr+1,dp);
        }
        int exclude=0+solveUsingMem(cuboids,prev,curr+1,dp);
        int finalAns=Math.max(include,exclude);
        dp[prev+1][curr]=finalAns;
        return dp[prev+1][curr];
    }
    public int maxHeight(int[][] cuboids) {
        int prev=-1;
        int curr=0;
        for(int i=0; i<cuboids.length; i++){
            Arrays.sort(cuboids[i]);
        }
        Arrays.sort(cuboids,new MyComparator());
        int n=cuboids.length;
        int[][] dp=new int[n+1][n+1];
        for(int i=0; i<cuboids.length; i++){
            Arrays.fill(dp[i],-1);
        }
      //  int finalAns=solveUsingRec(cuboids,prev,curr);
      int finalAns=solveUsingMem(cuboids,prev,curr,dp);
        return finalAns;
    }
}