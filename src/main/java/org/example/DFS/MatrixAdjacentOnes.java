package org.example.DFS;

import java.util.List;

public class MatrixAdjacentOnes {
    public static void main(String[] args) {
        int[][] al = {{1,1,0,1},
                {0,1,0,1},
                {1,1,1,1}};
        System.out.println(countConnections(al));
    }
    private static final int[] rowDir = {-1,-1,-1,0,0,1,1,1};
    private static final int[] colDir = {-1,0,1,-1,1,-1,0,1};
    public static int countConnections(int[][] matrix) {
        if (matrix==null || matrix.length==0){
            return 0;
        }
        int rows=matrix.length;
        int cols=matrix[0].length;
        int count=0;
        for (int i=0;i<rows;i++){
            for (int j=0;j<cols;j++){
                if(matrix[i][j]==1){
                    for (int l=0;l<8;l++){
                        if (i+rowDir[l]>=0 && i+rowDir[l]<matrix.length && j+colDir[l]>=0 && j+colDir[l]<matrix[0].length && matrix[i+rowDir[l]][j+colDir[l]]==1){
                            count++;
                        }
                    }
                }
            }
        }
        return count/2;
    }
    static int depthFirstSearchForElementVisit(int[][] matrix,
                                               boolean[][] elementVisited, int r, int c){
        if (r<0 || r>=matrix.length || c<0 || c>=matrix[0].length || matrix[r][c]==0){
            return 0;
        }
        int count=1;
        elementVisited[r][c]=true;
        for (int i=0;i<8;i++){
            count+=depthFirstSearchForElementVisit(matrix, elementVisited, r+rowDir[i], c+colDir[i]);
        }
        return count;
    }
}
