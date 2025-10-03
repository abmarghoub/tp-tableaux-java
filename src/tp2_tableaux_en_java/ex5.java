package tp2_tableaux_en_java;

import java.util.Scanner;

public class ex5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
			System.out.println("Entrez la taille du tableau");
			int n=sc.nextInt();
			int[]t= new int[n];
			for (int i = 0; i < t.length; i++) {
			        System.out.print("Entrez les éléments du tableau : ");
			        t[i] = sc.nextInt();
			}
			int val=-1;
			for (int i=0;i<t.length;i++) {
				if (t[i]==1) {
					val =i;
					break;
				}
		    }
			if (val == -1) {
		        System.out.println("Le tableau n'est pas une permutation circulaire.");
		        sc.close();
		        return;}
		        boolean estCirculaire = true;
		        for (int i = 0; i < n; i++) {
		            int ex = i + 1;
		            int actuale = t[(val + i) % n]; 
		            if (actuale != ex) {
		                estCirculaire = false;
		                break;
		            }
		        }

		        if (estCirculaire) {
		            System.out.println("Le tableau est une permutation circulaire valide.");
		        } else {
		            System.out.println("Le tableau n'est pas une permutation circulaire.");
		        }

		        sc.close();
			
	}
}
	
