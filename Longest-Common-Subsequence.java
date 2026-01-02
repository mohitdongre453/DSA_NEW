class Solution {
    public static int solveUsingRec(String text1,String text2,int i,int j){
        if(i>=text1.length()){
            return 0;
        }
        if(j>=text2.length()){
            return 0;
        }
        int finalAns=0;
        if(text1.charAt(i)==text2.charAt(j)){
            finalAns=1+solveUsingRec(text1,text2,i+1,j+1);
        }
        else{
            int option1=0+solveUsingRec(text1,text2,i+1,j);
            int option2=0+solveUsingRec(text1,text2,i,j+1);
            finalAns=Math.max(option1,option2);
        }
        return finalAns;
    }
    public static int solveUsingMem(String text1,String text2,int i,int j,int[][] dp){
        if(i>=text1.length()){
            return 0;
        }
        if(j>=text2.length()){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int finalAns=0;
        if(text1.charAt(i)==text2.charAt(j)){
            finalAns=1+solveUsingMem(text1,text2,i+1,j+1,dp);
        }
        else{
            int option1=0+solveUsingMem(text1,text2,i+1,j,dp);
            int option2=0+solveUsingMem(text1,text2,i,j+1,dp);
            finalAns=Math.max(option1,option2);
        }
        dp[i][j]=finalAns;
        return finalAns;
    }
    public static int solveUsingTab(String text1,String text2){
        int len1=text1.length();
        int len2=text2.length();
        int[][] dp=new int[len1+1][len2+1];
        for(int i=text1.length()-1; i>=0; i--){
            for(int j=text2.length()-1; j>=0; j--){
                int finalAns=0;
                if(text1.charAt(i)==text2.charAt(j)){
                    finalAns=1+dp[i+1][j+1];
                }
                else{
                    int option1=0+dp[i+1][j];
                    int option2=0+dp[i][j+1];
                    finalAns=Math.max(option1,option2);
                }
                dp[i][j]=finalAns;
            }
        }
        return dp[0][0];
    }
    public static int solveUsingTabSO(String text1,String text2){
        int n=text1.length();
        int[] prev=new int[n+1];
        int[] curr=new int[n+1];
        for(int i=text1.length()-1; i>=0; i--){
            for(int j=text2.length()-1; j>=0; j--){
                int finalAns=0;
                if(text1.charAt(i)==text2.charAt(j)){
                    finalAns=1+prev[j+1];
                }
                else{
                    int option1=0+prev[j];
                    int option2=0+curr[j+1];
                    finalAns=Math.max(option1,option2);
                }
                curr[j]=finalAns;
            }
            System.arraycopy(curr,0,prev,0,text1.length());
        }
        return prev[0];
    }
    public int longestCommonSubsequence(String text1, String text2) {
        int i=0;
        int j=0;
        int len1=text1.length();
        int len2=text2.length();
        int[][] dp=new int[len1+1][len2+1];
        for(int index1=0; index1<len1+1; index1++){
            for(int index2=0; index2<len2+1; index2++){
                dp[index1][index2]=-1;
            }
        }
      //  int finalAns=solveUsingRec(text1,text2,i,j);
        //int finalAns=solveUsingMem(text1,text2,i,j,dp);
      //  int finalAns=solveUsingTab(text1,text2);
      int finalAns=solveUsingTabSO(text1,text2);
        return finalAns;
    }
}