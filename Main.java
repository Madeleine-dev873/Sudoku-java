import java.util.Scanner;
import java.io.PrintStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

public class Main {
    public static void main(String[] args) {
        try {
            // ✅ Activer UTF-8 pour System.out
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            System.out.println("⚠ Erreur : L'encodage UTF-8 n'est pas supporté.");
        }

        System.out.println("Bienvenue sur le Sudoku !");

        Scanner scanner = new Scanner(System.in);
        Grille grille = new Grille();

        try {
            grille.chargerGrille("sudoku.txt"); // Charger la grille depuis un fichier
        } catch (IOException e) {
            System.out.println("Erreur lors du chargement du fichier : " + e.getMessage());
            return;
        }

        Sudoku sudoku = new Sudoku(grille.getGrille());

        Joueur joueur = new Joueur(grille.getGrille(), scanner, sudoku);
        
        while (true) {
            System.out.println("\nGrille actuelle :");
            sudoku.afficherGrille();

            System.out.println("\nOptions :");
            System.out.println("1 - Remplir une case");
            System.out.println("2 - Résoudre automatiquement");
            System.out.println("3 - Quitter");
            System.out.print("Choisissez une option : ");
            
            int choix = scanner.nextInt();

            if (choix == 1) {
                joueur.ajouterChiffre(); // L'utilisateur ajoute un chiffre
            } else if (choix == 2) {
                System.out.println("\nRésolution en cours...");
                if (sudoku.resoudre()) {
                    System.out.println("\nGrille résolue avec succès !");
                    sudoku.afficherGrille();
                } else {
                    System.out.println("\nImpossible de résoudre la grille.");
                }
                break;
            } else if (choix == 3) {
                System.out.println("Merci d'avoir joué !");
                break;
            } else {
                System.out.println("Option invalide, veuillez réessayer.");
            }
        }

        scanner.close();
    }
}
