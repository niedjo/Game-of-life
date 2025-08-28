class GameOfLife {

    static final int N = 5;

    static int liveNeighbors(int[][] g, int r, int c) {
        int count = 0;
        for (int i = r - 1; i <= r + 1; i++) {
            for (int j = c - 1; j <= c + 1; j++) {
                if (i >= 0 && i < N && j >= 0 && j < N && (i != r || j != c)) {
                    count += g[i][j];
                }
            }
        }
        return count;
    }

    static int[][] nextGeneration(int[][] g) {
        int[][] newGrid = new int[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                int neighbors = liveNeighbors(g, i, j);
                if (g[i][j] == 1 && (neighbors == 2 || neighbors == 3))
                    newGrid[i][j] = 1;
                else if (g[i][j] == 0 && neighbors == 3)
                    newGrid[i][j] = 1;
                else
                    newGrid[i][j] = 0;
            }
        }
        return newGrid;
    }

    static void printGrid(int[][] g) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(g[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}

public class App {
    public static void main(String[] args) {
        int[][] blinker = {
            {0,0,0,1,0},
            {0,0,1,0,0},
            {0,0,1,0,0},
            {0,0,1,0,0},
            {0,0,0,0,0}
        };

        // On peut appeler directement les méthodes static sans créer d'instance
        GameOfLife.printGrid(blinker);
        int[][] g1 = GameOfLife.nextGeneration(blinker);
        GameOfLife.printGrid(g1);
        int[][] g2 = GameOfLife.nextGeneration(g1);
        GameOfLife.printGrid(g2);
    }
}
