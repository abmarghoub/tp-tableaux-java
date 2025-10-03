package tp2_tableaux_en_java;
import java.util.Scanner;
public class ex6 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez la taille du tableau : ");
        int n = sc.nextInt();
        int[] t = new int[n];
        System.out.println("Entrez les éléments du tableau : ");
        for (int i = 0; i < n; i++) {
            t[i] = sc.nextInt();
        }
        int s = 0;
        int max = t[0]; 

        for (int i = 0; i < n; i++) {
            s += t[i];
            if (s > max) {
                max = s;
            }
            if (s < 0) {
                s = 0;
            }
        }

        System.out.println("La somme maximale d’une sous-suite contiguë est : " + max);

        sc.close();
    }

}
