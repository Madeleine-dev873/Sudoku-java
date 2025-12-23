public class Sudoku {
    public static void afficherSudokuSimple(int[][] grille) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print((grille[i][j] == 0 ? "." : grille[i][j]) + " ");
            }
            System.out.println();
        }
    }

    public static void afficherSudokuBordures(int[][] grille) {
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0 && i != 0) {
                System.out.println("---------------------");
            }
            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0 && j != 0) {
                    System.out.print("| ");
                }
                System.out.print((grille[i][j] == 0 ? "." : grille[i][j]) + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] grilleExemple = {
            {8, 5, 0, 0, 0, 2, 0, 4, 0},
            {7, 0, 2, 0, 0, 0, 0, 0, 9},
            {0, 4, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 1, 7, 0, 0, 0, 0, 2},
            {3, 5, 0, 0, 9, 0, 0, 0, 0},
            {4, 0, 0, 0, 0, 8, 0, 7, 0},
            {0, 1, 7, 0, 0, 0, 0, 0, 0},
            {0, 3, 0, 6, 4, 0, 0, 0, 0}
        };

        // Choisissez l'affichage que vous voulez tester
        System.out.println("Affichage Simple :");
        afficherSudokuSimple(grilleExemple);

        System.out.println("\nAffichage avec Bordures :");
        afficherSudokuBordures(grilleExemple);
    }
}
