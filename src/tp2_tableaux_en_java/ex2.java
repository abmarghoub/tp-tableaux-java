package tp2_tableaux_en_java;

import java.util.Scanner;

public class ex2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
			System.out.println("Entrez la taille du tableau");
			int n=sc.nextInt();
		    if (n<=1000) {
		    int[] t = new int[n];
		    for (int i = 0; i < t.length; i++) {
		        System.out.print("Entrez les éléments du tableau : ");
		        t[i] = sc.nextInt();
		    }
		    
		    for (int i = 1; i < t.length - 1; i++) {
                if (t[i] >= t[i + 1] && t[i] >= t[i - 1]) {
                    System.out.println(t[i]);
                }
		    			
		    } 
		    }else {System.out.println("la taille >= 1000");
		    } 
	sc.close();	
		
	}

}
