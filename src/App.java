// Classe représentant le jeu de la vie de Conway
class GameOfLife {

    // Taille de la grille (NxN)
    static final int N = 5;

    /**
     * Compte le nombre de voisins vivants autour de la cellule à la position (r, c)
     * @param g La grille actuelle
     * @param r Ligne de la cellule
     * @param c Colonne de la cellule
     * @return Le nombre de voisins vivants
     */
    static int liveNeighbors(int[][] g, int r, int c) {
        int count = 0;
        // Parcours des 3x3 cellules autour de (r, c)
        for (int i = r - 1; i <= r + 1; i++) {
            for (int j = c - 1; j <= c + 1; j++) {
                // Vérifie que l'on est dans la grille et que ce n'est pas la cellule elle-même
                if (i >= 0 && i < N && j >= 0 && j < N && (i != r || j != c)) {
                    count += g[i][j]; // Ajoute 1 si le voisin est vivant
                }
            }
        }
        return count;
    }

    /**
     * Calcule la prochaine génération à partir de la grille actuelle
     * @param g La grille actuelle
     * @return La nouvelle grille représentant la génération suivante
     */
    static int[][] nextGeneration(int[][] g) {
        int[][] newGrid = new int[N][N];

        // Parcours de chaque cellule de la grille
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                int neighbors = liveNeighbors(g, i, j); // Nombre de voisins vivants

                // Règles du jeu de la vie :
                // 1. Une cellule vivante avec 2 ou 3 voisins vivants survit
                // 2. Une cellule morte avec exactement 3 voisins vivants devient vivante
                // 3. Sinon, la cellule reste morte ou meurt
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

    /**
     * Affiche la grille dans la console
     * @param g La grille à afficher
     */
    static void printGrid(int[][] g) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(g[i][j] + " "); // Affiche chaque cellule
            }
            System.out.println(); // Nouvelle ligne pour chaque rangée
        }
        System.out.println(); // Ligne vide pour séparer les générations
    }
}

// Classe principale contenant la méthode main
public class App {
    public static void main(String[] args) {

        // Initialisation d'un motif "blinker" dans la grille
        int[][] blinker = {
            {0,0,0,1,0},
            {0,0,1,0,0},
            {0,0,1,0,0},
            {0,0,1,0,0},
            {0,0,0,0,0}
        };

        // Affichage de la grille initiale
        System.out.println("Grille initiale :");
        GameOfLife.printGrid(blinker);

        // Calcul et affichage de la première génération
        int[][] g1 = GameOfLife.nextGeneration(blinker);
        System.out.println("Première génération :");
        GameOfLife.printGrid(g1);

        // Calcul et affichage de la deuxième génération
        int[][] g2 = GameOfLife.nextGeneration(g1);
        System.out.println("Deuxième génération :");
        GameOfLife.printGrid(g2);
    }
}
