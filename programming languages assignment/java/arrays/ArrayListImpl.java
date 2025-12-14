public class ArrayListImpl {
    private int[] data;
    private int size;

    public ArrayListImpl(int capacity) {
        data = new int[capacity];
        size = 0;
    }

    // Insert
    public void insert(int value) {
        if (size < data.length) {
            data[size++] = value;
        }
    }

    // Delete by Value
    public void delete(int value) {
        for (int i = 0; i < size; i++) {
            if (data[i] == value) {
                for (int j = i; j < size - 1; j++) {
                    data[j] = data[j + 1];
                }
                size--;
                return;
            }
        }
    }

    // Update
    public void update(int index, int value) {
        if (index >= 0 && index < size) {
            data[index] = value;
        }
    }

    // Traverse
    public void traverse() {
        for (int i = 0; i < size; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }
}