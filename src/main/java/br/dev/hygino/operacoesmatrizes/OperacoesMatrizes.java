package br.dev.hygino.operacoesmatrizes;

import java.math.BigDecimal;

public class OperacoesMatrizes {

    public static void main(String[] args) {
        Matrix m = new Matrix(doubleToBigDecimalArray(new double[][]{
            {1, 2, 3},
            {4, 5, 6}}));

        //System.out.println(m.getDimensions());
        //m.showData();
        var result = m.matrixScalarProduct(7);
        result.showData();
        System.out.println(result.isSquareMatrix());
    }

    static BigDecimal[][] doubleToBigDecimalArray(double values[][]) {
        final int lines = values.length, rows = values[0].length;
        BigDecimal[][] matrix = new BigDecimal[lines][rows];
        for (int i = 0; i < lines; i++) {
            for (int j = 0; j < rows; j++) {
                matrix[i][j] = BigDecimal.valueOf(values[i][j]);
            }
        }

        return matrix;
    }
}
