package prac204;

// Обобщённый класс Matrix<T extends Number>.
// Операции: сложение, вычитание, умножение на скаляр, умножение матриц.
public class Matrix<T extends Number> {
    private final T[][] data;
    private final int rows;
    private final int cols;

    @SuppressWarnings("unchecked")
    public Matrix(T[][] data) {
        if (data == null || data.length == 0 || data[0].length == 0) {
            throw new IllegalArgumentException("Некорректная матрица");
        }
        this.rows = data.length;
        this.cols = data[0].length;
        this.data = data;
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public T get(int i, int j) {
        return data[i][j];
    }

    // Сложение матриц
    public Matrix<Double> add(Matrix<? extends Number> other) {
        checkSameSize(other);
        Double[][] result = new Double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = data[i][j].doubleValue() + other.data[i][j].doubleValue();
            }
        }
        return new Matrix<>(result);
    }

    // Вычитание матриц
    public Matrix<Double> subtract(Matrix<? extends Number> other) {
        checkSameSize(other);
        Double[][] result = new Double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = data[i][j].doubleValue() - other.data[i][j].doubleValue();
            }
        }
        return new Matrix<>(result);
    }

    // Умножение на скаляр
    public Matrix<Double> multiplyByScalar(double scalar) {
        Double[][] result = new Double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = data[i][j].doubleValue() * scalar;
            }
        }
        return new Matrix<>(result);
    }

    // Умножение матриц
    public Matrix<Double> multiply(Matrix<? extends Number> other) {
        if (this.cols != other.rows) {
            throw new IllegalArgumentException("Размеры матриц несовместимы");
        }
        Double[][] result = new Double[this.rows][other.cols];
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < other.cols; j++) {
                double sum = 0;
                for (int k = 0; k < this.cols; k++) {
                    sum += this.data[i][k].doubleValue() * other.data[k][j].doubleValue();
                }
                result[i][j] = sum;
            }
        }
        return new Matrix<>(result);
    }

    private void checkSameSize(Matrix<? extends Number> other) {
        if (this.rows != other.rows || this.cols != other.cols) {
            throw new IllegalArgumentException("Размеры матриц должны совпадать");
        }
    }

    public void print() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(data[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
