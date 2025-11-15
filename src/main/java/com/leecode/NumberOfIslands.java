package com.leecode;

public class NumberOfIslands {

    private int[][] map;

    // private int num = 0;
    
    private void dfs(int r, int c) {
        if (map[r][c] == 0) {
            return;
        }
        map[r][c] = 0;
        // Check the element below.
        if (c < map.length - 1 && c > 1) {
            dfs(r, c-1);
        }
        // check element left
        if (r < map[0].length - 1 && r > 0) {
            dfs(r - 1, c);
        }
        // check element above
        if (r < map.length - 1) {
            dfs(r + 1, c);
        }
        // check element right
        if (c < map[0].length - 1) {
            dfs(r, c + 1);
        }
    }


    public int solution(int[][] map) {
        this.map = map;
        int num = 0;
    

        for (int i = 0;  i<= map.length - 1; i++) {
            for (int j = 0; j < map[0].length; j++) {
                if (map[i][j] == 1) {
                    num++;
                    dfs(i, j);
                }                
            }
        }
        return num; 
    }

    public static void main(String[] args) {
        // Define an two dimension array variable map
        int[][] map = {
            {1, 0, 0, 0, 1, 0, 0, 0},
            {1, 0, 1, 1, 1, 0, 0, 0},
            {1, 0, 0, 0, 0, 0, 1, 0},
            {1, 0, 1, 1, 1, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 0, 0},
            {1, 0, 1, 1, 1, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 0, 0},
            {1, 0, 1, 1, 1, 0, 0, 1},
        };
        NumberOfIslands object = new NumberOfIslands();
        System.out.println(object.solution(map));        
        
    }
}
