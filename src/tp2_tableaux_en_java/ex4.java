package tp2_tableaux_en_java;
import java.util.Scanner;
public class ex4 {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Entrez le nombre de lignes : ");
	        int ln = sc.nextInt();
	        System.out.print("Entrez le nombre de colonnes : ");
	        int col = sc.nextInt();

	        int[][] mat = new int[ln][col];

	        System.out.println("Entrez les éléments (0 ou 1) :");
	        for (int i = 0; i < ln; i++) {
	            for (int j = 0; j < col; j++) {
	                mat[i][j] = sc.nextInt();
	            }
	        }
	        int maxArea = 0;
	        int topln = 0, bottomln = 0, leftCol = 0, rightCol = 0;
	        for (int i1 = 0; i1 < ln; i1++) {
	            for (int j1 = 0; j1 < col; j1++) {
	                if (mat[i1][j1] == 1) {
	                    for (int i2 = i1; i2 < ln; i2++) {
	                        for (int j2 = j1; j2 < col; j2++) {
	                            boolean allOnes = true;
	                            
	                            for (int r = i1; r <= i2; r++) {
	                                for (int c = j1; c <= j2; c++) {
	                                    if (mat[r][c] != 1) {
	                                        allOnes = false;
	                                        break;
	                                    }
	                                }
	                                if (!allOnes) break;
	                            if (allOnes) {
	                                int area = (i2 - i1 + 1) * (j2 - j1 + 1);
	                                if (area > maxArea) {
	                                    maxArea = area;
	                                    topln = i1;
	                                    bottomln = i2;
	                                    leftCol = j1;
	                                    rightCol = j2;
	                                }
	                            }
	                        }
	                    }
	                }
	            }
	        }

	        System.out.println("Plus grand rectangle de 1 :");
	        System.out.println("Coordonnées : (" + topln + "," + leftCol + ") -> (" + bottomln + "," + rightCol + ")");

	        sc.close();
	    }

 }
}
