class Solution {
    public List<List<String>> solveNQueens(int n) {
        
        char ans[][]= new char[n][n];
        for(int i=0; i< n; i++ ){
            for(int j=0; j<n; j++){
                ans[i][j]='.';
            }
        }
        List<List<String>>li= new ArraysList<>();
        solve(ans,0,li);
    }

    public void solve(char [][]ans,int i, List<List<String>>li){
        int n= ans.length;

        if(i==n){

        }
        
        for(int j=0 ; j< n; i++){
            if(ans[i][j]== '.')
            if(isSafe(i, j, ans)){
                ans[i][j]='Q';
                solve(ans,i+1, li);
                
            }
        }
    }

    public Boolean isSafe(int row ,int col, char[][]ans){
        int n= ans.length;

        for(int i=0 ; i<n ;i++){ //  row
            if(ans[i][col]=='Q') return false;
        }

        for(int i=0 ; i<n ;i++){ // 
            if(ans[row][i]=='Q') return false;
        }


        int i=row;
        int j= col;
        while(i>=0 && j< n){ // up right
            if(ans[i][j]=='Q') return false;
            i--; j++;
        }


        i=row;  j=col;
        while(i<n && j< n){// down right;
            if(ans[i][j]=='Q') return false;
            i++; j++;
        } 

        i=row; j=col;
        while(i<n && j>=0){ //down left
            if(ans[i][j]=='Q') return false;
            i++; j--;
        }


        i=row; j=row;
        while(i>=0 && j>=0){// up left
            if(ans[i][j]=='Q') return false;
            i--; j--;
        } 


        return true;
    }
}