class Solution {
    public void rotate(int[][] matrix) {
        //phele hum traspose lenge
        int n = matrix.length;
        for(int i = 0; i<n; i++){
            for(int j = i; j<n;j++){
             
             int temp= matrix[i][j];
             matrix[i][j]=matrix[j][i];
             matrix[j][i]=temp;
            }
        }
        //ab hum row ko reverse karenge;
        for(int i = 0; i<n; i++){
             int left=0;
             int rigth=n-1;
            while(left<rigth){
                int temp = matrix[i][left];
                matrix[i][left]=matrix[i][rigth];
                matrix[i][rigth]=temp;
                left++;
                rigth--;



            }
        }
        //print matrix;
        for(int i = 0; i<n; i++){
            for(int j= 0; j<n; j++){
                System.out.println(matrix[i][j]);
            }
            System.out.println();
        }
    }
}