import java.util.Arrays;
class Solution {
    public static void rotate(int[][] matrix) {
        if ( 1 > matrix.length || matrix.length > 20) {
            throw new IllegalArgumentException("Matrix properties are invalid!");
        }
        for (int[] matrice : matrix) {
            if (matrice.length != matrix.length) {
                throw new IllegalArgumentException("The Matrix has an illegal matrix in it!");
            }
            for (int value : matrice) {
                if (value < -1000 || value > 1000) {
                    throw new IllegalArgumentException("The Matrix has an illegal value in it!");
                }
            }
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length / 2; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[i][(matrix.length - 1) - j];
                matrix[i][(matrix.length - 1) - j] = temp;
            }
            for (int k = matrix.length - 1; k > i; k--) {
                int temp = matrix[i][(matrix.length - 1) - k];
                matrix[i][(matrix.length - 1) - k] = matrix[k][i];
                matrix[k][i] = temp;
            }
        } 
    }
    public static void main(String[] args) {
        int[][] matrix = {{1,2,3},{4,5,6},{7,8,9}};
        MatrixExpander expander = ((int[][] matrice) -> {
            String s = "";
            for (int[] mat : matrice){
                s += Arrays.toString(mat);
        } return s;});
        System.out.println("Input: " + "(" + expander.arrayExpand(matrix) + ")");
        rotate(matrix);
        System.out.println("Output: " + "(" + expander.arrayExpand(matrix) + ")");
        int[][] matrix2 = {{5,1,9,11},{2,4,8,10},{13,3,6,7},{15,14,12,16}};
        System.out.println("Input: " + "(" + expander.arrayExpand(matrix2) + ")");
        rotate(matrix2);
        System.out.println("Output: " + "(" + expander.arrayExpand(matrix2) + ")");
    }
}

abstract interface MatrixExpander{
    public String arrayExpand(int[][] matrix);
}