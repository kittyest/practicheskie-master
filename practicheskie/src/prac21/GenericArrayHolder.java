package prac21;

public class GenericArrayHolder<T> {

    private T[] array;

    public GenericArrayHolder(T[] array) {
        this.array = array;
    }

    public T getElementByIndex(int index) {
        if (index < 0 || index >= array.length) {
            throw new IndexOutOfBoundsException(
                    "Индекс " + index + " выходит за границы массива!"
            );
        }

        return array[index];
    }

    public T[] getArray() {
        return array;
    }
}

