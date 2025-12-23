import java.io.*;

public class Grille {
    
    private int[][] grille;
    private static final int TAILLE = 9;

    public Grille() {
        grille = new int[TAILLE][TAILLE];
    }

    public void chargerGrille(String cheminFichier) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(cheminFichier))) {
            for (int i = 0; i < TAILLE; i++) {
                String ligne = br.readLine();
                if (ligne == null) {
                    throw new IOException("Fichier incomplet");
                }
                String[] valeurs = ligne.trim().split("\\s+");
                if (valeurs.length != TAILLE) {
                    throw new IOException("Ligne incorrecte dans le fichier");
                }
                for (int j = 0; j < TAILLE; j++) {
                    grille[i][j] = Integer.parseInt(valeurs[j]);
                }
            }
        }
    }

    public void afficherGrille() {
        for (int i = 0; i < TAILLE; i++) {
            if (i % 3 == 0 && i != 0) {
                System.out.println("-------+-------+-------");
            }
            for (int j = 0; j < TAILLE; j++) {
                if (j % 3 == 0 && j != 0) {
                    System.out.print(" | ");
                }
                System.out.print((grille[i][j] == 0 ? "." : grille[i][j]) + " ");
            }
            System.out.println();
        }
    }

    public boolean setValeur(int ligne, int colonne, int valeur) {
        if (valeur < 1 || valeur > 9) {
            System.out.println("⚠ Valeur invalide. Entrez un chiffre entre 1 et 9.");
            return false;
        }
        if (ligne < 0 || ligne >= TAILLE || colonne < 0 || colonne >= TAILLE) {
            System.out.println("⚠ Coordonnées hors de la grille !");
            return false;
        }
        if (grille[ligne][colonne] != 0) {
            System.out.println("⚠ La case est déjà remplie.");
            return false;
        }
        grille[ligne][colonne] = valeur;
        return true;
    }

    public int[][] getGrille() {
        return grille;
    }

    public boolean estTerminee() {
        for (int i = 0; i < TAILLE; i++) {
            for (int j = 0; j < TAILLE; j++) {
                if (grille[i][j] == 0) {
                    return false;
                }
            }
        }
        return true;
    }
}