package tp2_tableaux_en_java;
import java.util.Scanner;
public class ex3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Entrez la taille du tableau");
		int n=sc.nextInt();
		int[][] Ms = new int[n][n];
		int val = 1;
		int top = 0, bottom = Ms.length - 1;
		int left = 0, right = Ms[0].length - 1;

		while (top <= bottom && left <= right) {
		for (int i = left; i <= right; i++) {
			Ms[top][i] = val++;
		}
		top++;
		for (int i = top; i <= bottom; i++) {
			Ms[i][right] = val++;
		}
		right--;
		if (top <= bottom) {
		for (int i = right; i >= left; i--) {
			Ms[bottom][i] = val++;
		}
		bottom--;
		}
		if (left <= right) {
		for (int i = bottom; i >= top; i--) {
			Ms[i][left] = val++;
		}
		left++;
		}
		
		}System.out.println("La matrice en spirale pour n="+n+" est :");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(Ms[i][j] + "\t");
            }
            System.out.println();
        }

        sc.close();
	}

}
