package tp2_tableaux_en_java;
import java.util.Scanner;

public class ex8 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la taille du tableau : ");
        int n = sc.nextInt();

        int[] t = new int[n];
        System.out.println("Entrez les éléments du tableau : ");
        for (int i = 0; i < n; i++) {
            t[i] = sc.nextInt();
        }
        boolean[] present = new boolean[n + 1]; 
        for (int i = 0; i < n; i++) {
            if (t[i] >= 1 && t[i] <= n) {
                present[t[i]] = true;
            }
        }
        System.out.print("Éléments manquants : ");
        boolean aucun = true;
        for (int i = 1; i <= n; i++) {
            if (!present[i]) {
                System.out.print(i + " ");
                aucun = false;
            }
        }

        if (aucun) {
            System.out.print("Aucun (tous les nombres de 1 à " + n + " sont présents).");
        }

        sc.close();
    }

}
