class Solution {
    public void rotate(int[][] matrix) {
        //phele matrix ka transpose karo;
        int n = matrix.length;
        for(int i = 0; i<n; i++){
            for(int j =i; j<n;j++){
             //swaping 
             int temp = matrix[i][j];
             matrix[i][j]= matrix[j][i];
             matrix[j][i]=temp;

            }
        }
        //reverse;
        for( int i = 0; i<n; i++){
        int left= 0;
        int right= n-1;

        while(left<right){
        int temp= matrix[i][left];
        matrix[i][left]=matrix[i][right];
        matrix[i][right]=temp;
        left++;
        right--;
        }

        }//ab print karo 
        for(int i = 0; i<n; i++){
            for(int j= 0; j<n; j++){
                System.out.println(matrix[i][j]);

                
            }System.out.println();
           
        }

    }
}