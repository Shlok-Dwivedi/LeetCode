class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        int rows = grid.length;
        int cols = grid[0].length;
        int total = rows * cols;
        
        k = k % total;
        
        int[][] shifted = new int[rows][cols];
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int newFlatIndex = (i * cols + j + k) % total;
                
                int newRow = newFlatIndex / cols;
                int newCol = newFlatIndex % cols;
                
                shifted[newRow][newCol] = grid[i][j];
            }
        }
        
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < rows; i++) {
            List<Integer> rowList = new ArrayList<>();
            for (int j = 0; j < cols; j++) {
                rowList.add(shifted[i][j]);
            }
            result.add(rowList);
        }
        
        return result;
    }
}
