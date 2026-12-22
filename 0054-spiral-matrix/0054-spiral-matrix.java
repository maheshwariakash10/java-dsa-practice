class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        ArrayList<Integer> li= new ArrayList<>();

        int left=0;
        int top=0;
        int down= matrix.length-1;
        // int 
        int right= matrix[0].length-1;

        while(top<= down && left <= right){


            for(int i=left; i<= right; i++){
                li.add(matrix[top][i]);
            }
            top++;

            for(int i= top; i<=down; i++){
                li.add(matrix[i][right]);
            }
            right--;

            if( top<=down){
                // right to left
            for(int i= right; i>= left; i--){
                li.add(matrix[down][i]);
            }
            }
            down--;

            if(left<= right){

            for(int i=down; i>=top; i--){
                li.add(matrix[i][left]);
            }
            }
            left++;
        }

        return li;
        
    }
}