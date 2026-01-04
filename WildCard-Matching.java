class Solution {
    public static boolean solveUsingRec(String s,String p,int i,int j){
        if(i>=s.length() && j>=p.length()){
            return true;
        }
        if(j>=p.length()){
            return false;
        }
        if(i>=s.length()){
            for(int k=j; k<p.length(); k++){
                if(p.charAt(k)!='*'){
                    return false;
                }
            }
            return true;
        }
        boolean finalAns=false;
        if(p.charAt(j)=='?' || s.charAt(i)==p.charAt(j)){
            finalAns=solveUsingRec(s,p,i+1,j+1);
            return finalAns;
        }
        else if(p.charAt(j)=='*'){
            boolean replaceEmptyString=solveUsingRec(s,p,i,j+1);
            boolean replaceAnyChar=solveUsingRec(s,p,i+1,j);
            finalAns=replaceEmptyString || replaceAnyChar;
            return finalAns;
        }
        return finalAns;
    }
    public static boolean solveUsingTab(String s,String p){
        int n=s.length();
        int m=p.length();
        boolean[][] dp=new boolean[n+1][m+1];
        dp[n][m]=true;
        for(int col=0; col<m; col++){
            boolean flag=true;
            for(int k=col; k<p.length(); k++){
                if(p.charAt(k)!='*'){
                    flag=false;
                }
            }
            dp[n][col]=flag;
        }
        boolean finalAns=false;
        for(int i=n-1; i>=0; i--){
            for(int j=m-1; j>=0; j--){
                if(p.charAt(j)=='?' || s.charAt(i)==p.charAt(j)){
                    dp[i][j]=dp[i+1][j+1];
                }
                else if(p.charAt(j)=='*'){
                    boolean replaceEmptyString=dp[i][j+1];
                    boolean replaceAnyChar=dp[i+1][j];
                    dp[i][j]=replaceEmptyString || replaceAnyChar;
                }
            }
        }
        return dp[0][0];
    }
    public static boolean solveUsingSO(String s,String p){
        int n=s.length();
        int m=p.length();
        boolean[] curr=new boolean[m+1];
        boolean[] next=new boolean[m+1];
        next[m]=true;
        for(int col=0; col<m; col++){
            boolean flag=true;
            for(int k=col; k<p.length(); k++){
                if(p.charAt(k)!='*'){
                    flag=false;
                }
            }
            next[col]=flag;
        }
        boolean finalAns=false;
        for(int i=n-1; i>=0; i--){
            for(int j=m-1; j>=0; j--){
                if(p.charAt(j)=='?' || s.charAt(i)==p.charAt(j)){
                    curr[j]=next[j+1];
                }
                else if(p.charAt(j)=='*'){
                    boolean replaceEmptyString=curr[j+1];
                    boolean replaceAnyChar=next[j];
                    curr[j]=replaceEmptyString || replaceAnyChar;
                }
                else{
                    curr[j]=false;
                }
            }
            System.arraycopy(curr,0,next,0,m+1);
        }
        return next[0];
    }
    public static boolean solveUsingMem(String s,String p,int i,int j,int[][] dp){
        if(i>=s.length() && j>=p.length()){
            return true;
        }
        if(j>=p.length()){
            return false;
        }
        if(i>=s.length()){ 
            for(int k=j; k<p.length(); k++){
                if(p.charAt(k)!='*'){
                    return false;
                }
            }
            return true;
        }
        if(dp[i][j]!=-1){
            return (dp[i][j]==1) ? true : false;
        }
        boolean finalAns=false;
        if(p.charAt(j)=='?' || s.charAt(i)==p.charAt(j)){
            finalAns=solveUsingMem(s,p,i+1,j+1,dp);
            dp[i][j]=(finalAns==true) ? 1 : 0;
            return (dp[i][j]==1) ? true : false;
        }
        else if(p.charAt(j)=='*'){
            boolean replaceEmptyString=solveUsingMem(s,p,i,j+1,dp);
            boolean replaceAnyChar=solveUsingMem(s,p,i+1,j,dp);
            finalAns=replaceEmptyString || replaceAnyChar;
            dp[i][j]=(finalAns==true) ? 1 : 0;
            return (dp[i][j]==1) ? true : false;
        }
        return (dp[i][j]==1) ? true : false;
    }
    public boolean isMatch(String s, String p) {
       // boolean finalAns=solveUsingRec(s,p,i,j);
        int n=s.length();
        int m=p.length();
        int[][] dp=new int[n+1][m+1];
        for(int i=0; i<n+1; i++){
            for(int j=0; j<m+1; j++){
                dp[i][j]=-1;
            }
        }
      // boolean finalAns=solveUsingMem(s,p,0,0,dp);
      // boolean finalAns=solveUsingTab(s,p);
      boolean finalAns=solveUsingSO(s,p);
        return finalAns;
    }
}