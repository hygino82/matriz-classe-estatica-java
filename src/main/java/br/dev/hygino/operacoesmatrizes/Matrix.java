package br.dev.hygino.operacoesmatrizes;

import java.math.BigDecimal;

public final class Matrix {

    private BigDecimal values[][];

    public Matrix(BigDecimal[][] values) {
        this.values = values;
    }

    public Dimensions getDimensions() {
        return new Dimensions(values.length, values[0].length);
    }

    public Matrix verifySum(Matrix matrix) {
        if (values.length != matrix.values.length && values[0].length != matrix.values[0].length) {
            throw new IllegalArgumentException("Differents sizes");
        }

        return calculateSum(this.values, matrix.values);
    }

    private Matrix calculateSum(BigDecimal[][] m, BigDecimal[][] n) {
        final int lines = m.length, rows = m[0].length;
        BigDecimal[][] result = new BigDecimal[lines][rows];
        for (int i = 0; i < lines; i++) {
            for (int j = 0; j < rows; j++) {
                result[i][j] = m[i][j].add(n[i][j]);
            }
        }
        return new Matrix(result);
    }

    public void showData() {
        final int lines = values.length, rows = values[0].length;
        for (int i = 0; i < lines; i++) {
            for (int j = 0; j < rows; j++) {
                System.out.printf("%.4f\t", values[i][j]);
            }
            System.out.println("");
        }
    }

    Matrix matrixScalarProduct(double scalar) {
        final int lines = values.length, rows = values[0].length;
        BigDecimal[][] result = new BigDecimal[lines][rows];
        for (int i = 0; i < lines; i++) {
            for (int j = 0; j < rows; j++) {
                result[i][j] = values[i][j].multiply(BigDecimal.valueOf(scalar));
            }
        }
        return new Matrix(result);
    }

    boolean isSquareMatrix() {
        return values.length == values[0].length;
    }
}
