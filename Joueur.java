import java.util.Scanner;

public class Joueur {
    private int[][] grille;
    private Scanner scanner;
    private Sudoku sudoku;

    public Joueur(int[][] grille, Scanner scanner, Sudoku sudoku) {
        this.grille = grille;
        this.scanner = scanner;
        this.sudoku = sudoku; // ✅ Initialisation correcte
    }

    // Permet à l'utilisateur de remplir une case
    public void ajouterChiffre() {
        System.out.print("Entrez la ligne (0-8) : ");
        int ligne = scanner.nextInt();
        System.out.print("Entrez la colonne (0-8) : ");
        int colonne = scanner.nextInt();
        System.out.print("Entrez un chiffre (1-9) : ");
        int chiffre = scanner.nextInt();
        scanner.nextLine(); // Vider le buffer

        // Vérification des entrées
        if (ligne < 0 || ligne >= 9 || colonne < 0 || colonne >= 9) {
            System.out.println("Erreur : Coordonnées invalides !");
            return;
        }
        if (chiffre < 1 || chiffre > 9) {
            System.out.println("Erreur : Le chiffre doit être entre 1 et 9 !");
            return;
        }

        // Vérifier si la case est déjà occupée
        if (grille[ligne][colonne] != 0) {
            System.out.println("Erreur : Cette case est déjà remplie !");
            return;
        }

        // ✅ Vérifier si le chiffre respecte les règles du Sudoku
        if (!sudoku.estValide(ligne, colonne, chiffre)) {
            System.out.println("⚠ Erreur : Ce chiffre ne respecte pas les règles du Sudoku !");
            return;
        }

        // Ajouter le chiffre à la grille
        grille[ligne][colonne] = chiffre;
        System.out.println("✅ Chiffre ajouté avec succès !");
    }
}
