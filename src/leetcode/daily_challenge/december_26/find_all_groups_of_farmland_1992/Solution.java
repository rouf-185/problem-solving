package leetcode.daily_challenge.december_26.find_all_groups_of_farmland_1992;

public class Solution {
    private int[] getBottomRight(int[][] land, boolean[][] visited, int x, int y) {
        int bottom = x;
        int right = y;
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{x, y});
        visited[x][y] = true;
        int[][] dir = {{0, 1}, {1, 0}};
        while(!queue.isEmpty()) {
            int[] top = queue.poll();
            bottom = Math.max(bottom, top[0]);
            right = Math.max(right, top[1]);
            for(int[] d : dir) {
                int newX = top[0] + d[0];
                int newY = top[1] + d[1];
                if(newX < land.length && newY < land[0].length && land[newX][newY] == 1 && visited[newX][newY] == false) {
                    queue.offer(new int[]{newX, newY});
                    visited[newX][newY] = true;
                }
            }
        }
        return new int[]{bottom, right};
    }
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        boolean[][] visited = new boolean[m][n];
        List<int[]> ans = new ArrayList<>();
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(land[i][j] == 1 && !visited[i][j]){
                    int top = i;
                    int left = j;
                    int[] bottomRight = getBottomRight(land, visited, i, j);
                    ans.add(new int[]{top, left, bottomRight[0], bottomRight[1]});
                }
            }
        }
        int[][] result = new int[ans.size()][4];
        int i = 0;
        for(int[] row : ans) {
            result[i++] = row; 
        }
        return result;
    }
}
