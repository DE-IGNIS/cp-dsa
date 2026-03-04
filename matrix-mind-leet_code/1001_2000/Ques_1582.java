public class Ques_1582 {
    public static void main(String[] args) {
      // int[][] mat  = {
      //       {1,0,0},
      //       {0,0,1},
      //       {1,0,0}
      // };
       
      int[][] mat  = {
            {1,0,0},{0,1,0},{0,0,1}
      };
       
       int m = mat.length ; 
       int n = mat[0].length;
       
       int[] rowCount = new int[m] ;
       int[] colCount = new int[n] ;
       
       for (int rows = 0 ; rows < m ; rows++){
           for (int cols = 0; cols < n ; cols++){
               if (mat[rows][cols] == 1) {
                 rowCount[rows] ++ ; 
                 colCount[cols] ++ ;
               }
              System.out.print(mat[rows][cols]);
           }
           System.out.println();
       }
       
       int specialCount = 0 ;
      
      for (int i = 0 ; i < m ; i++){
        for (int j = 0 ; j < n ; j++){
          if  (mat[i][j] == 1 && rowCount[i] == 1 && colCount[j] == 1)
            specialCount ++ ;
        }
      }
      System.out.println(specialCount);
    }
}

