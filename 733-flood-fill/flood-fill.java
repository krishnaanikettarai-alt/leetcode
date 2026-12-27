import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int originalColor = image[sr][sc];

        if (originalColor == color) {
            return image;
        }

        int rows = image.length;
        int cols = image[0].length;
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        Queue<int[]> queue = new ArrayDeque<>();
        image[sr][sc] = color;
        queue.offer(new int[]{sr, sc});

        while (!queue.isEmpty()) {
            int[] pixel = queue.poll();

            for (int[] direction : directions) {
                int row = pixel[0] + direction[0];
                int col = pixel[1] + direction[1];

                if (row >= 0 && row < rows && col >= 0 && col < cols
                        && image[row][col] == originalColor) {
                    image[row][col] = color;
                    queue.offer(new int[]{row, col});
                }
            }
        }

        return image;
    }
}