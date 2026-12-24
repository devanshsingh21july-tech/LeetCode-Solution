class Solution {
    public boolean isValid(int r,int c,char[][] mat,int n){
        //horo
        //ver
        for(int i=0;i<r;i++){
            if(mat[i][c]=='Q')return false;
        }
        //ld
        for(int i=r,j=c;i>=0 &&j>=0;i--,j--){
            if(mat[i][j]=='Q') return false;
        }
        //rd
        for(int i=r,j=c;i>=0 &&j<n;i--,j++){
            if(mat[i][j]=='Q') return false;
        }
        return true;
    }
    public void solve(int r, char[][] mat,List<List<String>> ans,int n){
        if(r==n){
            List<String> ds=new ArrayList<>();
            for(int i=0;i<n;i++){
                ds.add(new String(mat[i]));
            }
            ans.add(ds);
            return;
        }
        for(int c=0;c<n;c++){
            if(isValid(r,c,mat,n)){
                mat[r][c]='Q';
                solve(r+1,mat,ans,n);
                mat[r][c]='.';
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        char[][] mat=new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(mat[i],'.');  //filled dot 
        }
        List<List<String>> ans= new ArrayList<>();   //for saving ans
        solve(0,mat,ans,n);
        return ans;
    }
}