package methods.level3;

public class MatrixOperations {
    public static int[][] createRandomMatrix(int rows, int cols) {
        int[][] matrix = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = (int) (Math.random() * 10);
            }
        }
        return matrix;
    }

    public static int[][] addMatrices(int[][] a, int[][] b) {
        int[][] result = new int[a.length][a[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }
        return result;
    }

    public static int[][] subtractMatrices(int[][] a, int[][] b) {
        int[][] result = new int[a.length][a[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                result[i][j] = a[i][j] - b[i][j];
            }
        }
        return result;
    }

    public static int[][] multiplyMatrices(int[][] a, int[][] b) {
        int[][] result = new int[a.length][b[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b[0].length; j++) {
                for (int k = 0; k < a[0].length; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return result;
    }

    public static int[][] transposeMatrix(int[][] m) {
        int[][] transposed = new int[m[0].length][m.length];
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                transposed[j][i] = m[i][j];
            }
        }
        return transposed;
    }

    public static int determinant2x2(int[][] m) {
        return m[0][0] * m[1][1] - m[0][1] * m[1][0];
    }

    public static int determinant3x3(int[][] m) {
        return m[0][0] * (m[1][1] * m[2][2] - m[1][2] * m[2][1])
                - m[0][1] * (m[1][0] * m[2][2] - m[1][2] * m[2][0])
                + m[0][2] * (m[1][0] * m[2][1] - m[1][1] * m[2][0]);
    }

    public static double[][] inverse2x2(int[][] m) {
        int det = determinant2x2(m);
        if (det == 0) {
            return null;
        }
        double[][] inv = new double[2][2];
        inv[0][0] = m[1][1] / (double) det;
        inv[0][1] = -m[0][1] / (double) det;
        inv[1][0] = -m[1][0] / (double) det;
        inv[1][1] = m[0][0] / (double) det;
        return inv;
    }

    public static double[][] inverse3x3(int[][] m) {
        int det = determinant3x3(m);
        if (det == 0) {
            return null;
        }
        double[][] inv = new double[3][3];
        inv[0][0] = (m[1][1] * m[2][2] - m[1][2] * m[2][1]) / (double) det;
        inv[0][1] = -(m[0][1] * m[2][2] - m[0][2] * m[2][1]) / (double) det;
        inv[0][2] = (m[0][1] * m[1][2] - m[0][2] * m[1][1]) / (double) det;
        inv[1][0] = -(m[1][0] * m[2][2] - m[1][2] * m[2][0]) / (double) det;
        inv[1][1] = (m[0][0] * m[2][2] - m[0][2] * m[2][0]) / (double) det;
        inv[1][2] = -(m[0][0] * m[1][2] - m[0][2] * m[1][0]) / (double) det;
        inv[2][0] = (m[1][0] * m[2][1] - m[1][1] * m[2][0]) / (double) det;
        inv[2][1] = -(m[0][0] * m[2][1] - m[0][1] * m[2][0]) / (double) det;
        inv[2][2] = (m[0][0] * m[1][1] - m[0][1] * m[1][0]) / (double) det;
        return inv;
    }

    public static void displayMatrix(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                System.out.print(m[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public static void displayMatrix(double[][] m) {
        if (m == null) {
            System.out.println("Inverse does not exist (determinant is 0).");
            return;
        }
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                System.out.printf("%.2f\t", m[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] a = createRandomMatrix(3, 3);
        int[][] b = createRandomMatrix(3, 3);

        System.out.println("Matrix A:");
        displayMatrix(a);
        System.out.println("Matrix B:");
        displayMatrix(b);
        System.out.println("Addition (A + B):");
        displayMatrix(addMatrices(a, b));
        System.out.println("Subtraction (A - B):");
        displayMatrix(subtractMatrices(a, b));
        System.out.println("Multiplication (A * B):");
        displayMatrix(multiplyMatrices(a, b));
        System.out.println("Transpose of A:");
        displayMatrix(transposeMatrix(a));
        System.out.println("Determinant of A (3x3): " + determinant3x3(a));
        System.out.println("Inverse of A (3x3):");
        displayMatrix(inverse3x3(a));

        int[][] c = createRandomMatrix(2, 2);
        System.out.println("Matrix C (2x2):");
        displayMatrix(c);
        System.out.println("Determinant of C (2x2): " + determinant2x2(c));
        System.out.println("Inverse of C (2x2):");
        displayMatrix(inverse2x2(c));
    }
}