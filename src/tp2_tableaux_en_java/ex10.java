package tp2_tableaux_en_java;
import java.util.Scanner;
public class ex10 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] M = new int[3][3];

        System.out.println("Entrez les éléments de la matrice :");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                M[i][j] = sc.nextInt();
            }
        }
        int s = 0;
        for (int j = 0; j < 3; j++) {
            s += M[0][j];
        }

        boolean m = true;
        for (int i = 1; i < 3; i++) {
            int ln = 0;
            for (int j = 0; j < 3; j++) {
                ln += M[i][j];
            }
            if (ln != s) {
                m = false;
                break;
            }
        }
        if (m) {
            for (int j = 0; j < 3; j++) {
                int col = 0;
                for (int i = 0; i < 3; i++) {
                    col += M[i][j];
                }
                if (col != s) {
                    m = false;
                    break;
                }
            }
        }

        if (m) {
            int dg1 = 0;
            for (int i = 0; i < 3; i++) {
                dg1 += M[i][i];
            }
            if (dg1 != s) {
                m = false;
            }
        }
        if (m) {
            int dg2 = 0;
            for (int i = 0; i < 3; i++) {
                dg2 += M[i][2 - i];
            }
            if (dg2 != s) {
                m = false;
            }
        }

        if (m) {
            System.out.println("La matrice est un carré magique ");
        } else {
            System.out.println("La matrice n'est pas un carré magique ");
        }

        sc.close();
    }

}
