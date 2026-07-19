package org.example.Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Backtracking {
    public static void main(String[] args) {
        boolean[][] arr=new boolean[3][3];
        arr[1][1]=true;arr[1][2]=true;
        int[][] maze = {{1, 1, 0, 0, 1},
                        {1, 1, 1, 1, 0},
                        {1, 1, 1, 0, 1},
                        {0, 0, 1, 0, 0},
                        {1, 1, 1, 1, 1}};
        ratInMazeWithPathPrint();
        //System.out.println(ratInMaze(maze));
        //System.out.println(waysWithObstacle("",arr,0,0));
    }
    static int countWays(int row,int col){
        if (col==1 || row==1){
            return 1;
        }
        int left=countWays(row-1,col);
        int right=countWays(row,col-1);
        return left+right;
    }
    static List<String> ways(String p,int row, int col){
        if (col==1 && row==1){
            List<String> g=new ArrayList<>();
            g.add(p);
            return g;
        }
        List<String> g=new ArrayList<>();
        if (row>1){
            g.addAll(ways(p+'D',row-1,col));
        }
        if (col>1){
            g.addAll(ways(p+'R',row,col-1));
        }
        return g;
    }
    static List<String> waysIncludingDiagonal(String p,int row, int col){
        if (col==1 && row==1){
            List<String> g=new ArrayList<>();
            g.add(p);
            return g;
        }
        List<String> g=new ArrayList<>();
        if (row>1 && col>1){
            g.addAll(waysIncludingDiagonal(p+'D',row-1,col-1));
        }
        if (row>1){
            g.addAll(waysIncludingDiagonal(p+'V',row-1,col));
        }
        if (col>1){
            g.addAll(waysIncludingDiagonal(p+'H',row,col-1));
        }
        return g;
    }
    static List<String> waysWithObstacle(String p, boolean[][] arr, int row, int col){
        if (arr[col][row]){
            return new ArrayList<>();
        }
        if ((col==2 && row==2)){
            List<String> g=new ArrayList<>();
            g.add(p);
            return g;
        }
        List<String> g=new ArrayList<>();
        if (row<2){
            g.addAll(waysWithObstacle(p+'D',arr,row+1,col));
        }
        if (col<2){
            g.addAll(waysWithObstacle(p+'R',arr,row,col+1));
        }
        return g;
    }
    public static ArrayList<String> ratInMaze(int[][] maze) {
        // code here
        boolean[][] maz=new boolean[maze.length][maze[0].length];
        for (int i=0;i<maze.length;i++){
            for (int j=0;j<maze[0].length;j++){
                maz[i][j]=true;
            }
        }
        return waysWithObstacle("",maze,maz,0,0);
    }
    static ArrayList<String> waysWithObstacle(String p, int[][] arr,boolean[][] visited, int row, int col){
        if (row==arr.length-1 && col==arr[0].length-1){
            ArrayList<String> g=new ArrayList<>();
            g.add(p);
            return g;
        }
        if (arr[row][col]==0 || !visited[row][col]){
            return new ArrayList<>();
        }
        visited[row][col]=false;
        ArrayList<String> g=new ArrayList<>();
        if (row>0){
            g.addAll(waysWithObstacle(p+'U',arr,visited,row-1,col));
        }
        if (row<arr.length-1){
            g.addAll(waysWithObstacle(p+'D',arr,visited,row+1,col));
        }
        if (col>0){
            g.addAll(waysWithObstacle(p+'L',arr,visited,row,col-1));
        }
        if (col<arr[0].length-1){
            g.addAll(waysWithObstacle(p+'R',arr,visited,row,col+1));
        }
        visited[row][col]=true;
        return g;
    }
    public static void ratInMazeWithPathPrint() {
        // code here
        boolean[][] maz=new boolean[3][3];
        int[][] path=new int[3][3];
        for (int i=0;i<3;i++){
            for (int j=0;j<3;j++){
                maz[i][j]=true;
            }
        }
        waysWithObstaclePrintPath("",maz,0,0,path,1);
    }
    static void waysWithObstaclePrintPath(String p,boolean[][] visited, int row, int col, int[][] path, int step){
        if (row==visited.length-1 && col==visited[0].length-1){
            path[row][col]=step;
            for (int[] ar : path) {
                System.out.println(Arrays.toString(ar));
            }
            System.out.println(p);
            return;
        }
        if (!visited[row][col]){
            return;
        }
        visited[row][col]=false;
        path[row][col]=step;
        if (row<visited.length-1){
            waysWithObstaclePrintPath(p+'D',visited,row+1,col,path,step+1);
        }
        if (col<visited[0].length-1){
            waysWithObstaclePrintPath(p+'R',visited,row,col+1,path,step+1);
        }
        if (row>0){
            waysWithObstaclePrintPath(p+'U',visited,row-1,col,path,step+1);
        }
        if (col>0){
            waysWithObstaclePrintPath(p+'L',visited,row,col-1,path,step+1);
        }
        path[row][col] = 0;
        visited[row][col]=true;
    }
}
