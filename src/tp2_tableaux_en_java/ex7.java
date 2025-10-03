package tp2_tableaux_en_java;
import java.util.Scanner;
public class ex7 {
	public static int EltMajoritaire(int[] t) {
        int n = t.length;
        int max = t[0];
        for (int val : t) {
            if (val > max) max = val;
        }
        int[] frq = new int[max + 1];
        for (int val : t) {
            frq[val]++;
        }
        for (int val = 0; val <= max; val++) {
            if (frq[val] > n / 2) {
                return val;
            }
        }

        return -1; 
    }
	
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la taille du tableau : ");
        int n = sc.nextInt();

        int[] t = new int[n];
        System.out.println("Entrez les éléments du tableau : ");
        for (int i = 0; i < n; i++) {
            t[i] = sc.nextInt();
        }

        int major = EltMajoritaire(t);
        if (major != -1) {
            System.out.println("L'élément majoritaire est : " + major);
        } else {
            System.out.println("Aucun élément majoritaire.");
        }

        sc.close();
    }

}
