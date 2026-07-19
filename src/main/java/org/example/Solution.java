package org.example;

import java.util.LinkedList;
import java.util.Queue;

class Solution {
    static int count=0;
    public static int numIslands(char[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int[][] visited=new int[n][m];
        for (int i=0;i<n;i++){
            for (int j=0;j<m;j++){
                if (visited[i][j]==0 && grid[i][j]=='1'){
                    checkAllAdjacents(i,j,grid,visited);
                }
            }
        }
        return count;
    }
    static void checkAllAdjacents(int a, int b, char[][] grid, int[][] visited){
        count++;
        Queue<Pair<Integer,Integer>> que=new LinkedList<>();
        que.add(new Pair<>(a,b));
        int[] rows={0,-1,0,1};
        int[] cols={-1,0,1,0};
        while(!que.isEmpty()){
            int x=que.peek().first();
            int y=que.peek().second();
            que.remove();
            for (int i=0;i<4;i++){
                if (x+rows[i]>=0 && x+rows[i]<grid.length && y+cols[i]>=0 && y+cols[i]<grid[0].length && visited[x+rows[i]][y+cols[i]]==0 && grid[x+rows[i]][y+cols[i]]=='1'){
                    que.add(new Pair<>(x+rows[i],y+cols[i]));
                    visited[x+rows[i]][y+cols[i]]=1;
                }
            }
        }
    }
    record Pair<F, S>(F first, S second) {}

    public static void main(String[] args) {
        char[][] grid= {{'1','1','0','0','0'},{'1','1','0','0','0'},{'0','0','1','0','0'},{'0','0','0','1','1'}};
        System.out.println(numIslands(grid));
    }
}