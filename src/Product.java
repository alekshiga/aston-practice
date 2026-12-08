import java.util.Arrays;

public final class Matrix {

    private final int[][] data;

    public Matrix(int[][] data) {
        this.data = copy(data);
    }

    private static int[][] copy(int[][] source) {
        int[][] result = new int[source.length][];

        for (int i = 0; i < source.length; i++) {
            result[i] = source[i].clone();
        }

        return result;
    }

    public int get(int row, int column) {
        return data[row][column];
    }

    public int[][] getData() {
        return copy(data);
    }

    public Matrix add(Matrix other) {
        int[][] result = copy(data);

        for (int i = 0; i < data.length; i++) {
            if (data.length != other.data.length ||
                    data[i].length != other.data[i].length) {
                throw new IllegalArgumentException(
                        "Matrix sizes must match"
                );
            }

            for (int j = 0; j < data[i].length; j++) {
                result[i][j] += other.data[i][j];
            }
        }

        return new Matrix(result);
    }

    public Matrix multiply(int number) {
        int[][] result = copy(data);

        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                result[i][j] *= number;
            }
        }

        return new Matrix(result);
    }

    @Override
    public String toString() {
        return Arrays.deepToString(data);
    }
}