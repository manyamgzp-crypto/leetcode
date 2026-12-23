class Solution {
    public int diagonalSum(int[][] mat) {
     
     int sum = 0;
    
    //primary matrix;
     for(int i = 0; i<mat.length; i++){
        sum = sum +mat[i][i];
    }
    //secondary matrix;

     for(int i = 0; i<mat.length; i++){
        sum = sum+mat[i][mat.length-1-i];
     }
     //remove the element counted twice;

     if(mat.length%2!=0){
        
            sum = sum - mat[mat.length / 2][mat.length / 2];
        
     }
     return sum;
}
}