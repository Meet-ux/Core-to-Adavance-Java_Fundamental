import java.util.Scanner;

public class array2Dc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();
        int n = sc.nextInt();

        int[][] array = new int[m][n];

        // Taking input
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                array[i][j] = sc.nextInt();
            }
        }

        // Spiral Order Traversal
        int top = 0, bottom = m - 1;
        int left = 0, right = n - 1;

        while(top <= bottom && left <= right) {
            // 1. Left to Right
            for(int i = left; i <= right; i++) {
                System.out.print(array[top][i] + " -> ");
            }
            top++;

            // 2. Top to Bottom
            for(int i = top; i <= bottom; i++) {
                System.out.print(array[i][right] + " -> ");
            }
            right--;

            // 3. Right to Left
            if(top <= bottom) {
                for(int i = right; i >= left; i--) {
                    System.out.print(array[bottom][i] + " -> ");
                }
                bottom--;
            }

            // 4. Bottom to Top
            if(left <= right) {
                for(int i = bottom; i >= top; i--) {
                    System.out.print(array[i][left] + " -> ");
                }
                left++;
            }
        }

        sc.close();
    }
}
