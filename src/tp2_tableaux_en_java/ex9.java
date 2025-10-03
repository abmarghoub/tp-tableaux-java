package tp2_tableaux_en_java;
import java.util.Scanner;
public class ex9 {
	public static void DifferenceDiagonales(int[][] M, int n) {
        int sdp = 0;
        int sds = 0;

        for (int i = 0; i < n; i++) {
            sdp += M[i][i];           
            sds += M[i][n - 1 - i];   
        }

        int diff = Math.abs(sdp - sds);

        System.out.println("La somme du diagonale principale : " + sdp);
        System.out.println("La Somme du diagonale secondaire : " + sds);
        System.out.println("La différence absolue des diagonales: " + diff);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la taille de la matrice carrée : ");
        int n = sc.nextInt();

        int[][] M = new int[n][n];
        System.out.println("Entrez les éléments de la matrice : ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                M[i][j] = sc.nextInt();
            }
        }

        DifferenceDiagonales(M, n);

        sc.close();
    }
}
