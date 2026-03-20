import java.util.Comparator;

public class CustomArrayList {
    private int[] arr;
    private int index;
    private int size;

    public CustomArrayList() {
        this.size = 4;
        this.arr = new int[size];
        this.index = 0;
    }

    public void add(Integer value) {
        if (index == arr.length) {
            increaseCapacity();
        }
        arr[index++] = value;
    }

    private void increaseCapacity() {
        int newSize = size + (size / 2);
        int[] temporary = new int[newSize];

        for (int i = 0; i < arr.length; i++) {
            temporary[i] = arr[i];
        }

        this.arr = temporary;
        this.size = newSize;
    }

    @Override
    public String toString() {
        if (index == 0) return "[]";

        StringBuilder res = new StringBuilder("[");
        for (int i = 0; i < index; i++) {
            res.append(arr[i]);
            if (i < index - 1) {
                res.append(", ");
            }
        }
        return res.append("]").toString();
    }

    public void sort() {
        sort(Integer::compare);
    }

    public void sort(Comparator<Integer> comparator) {
        for (int i = 1; i < index; i++) {
            for (int j = index - 1; j >= i; j--) {
                if (comparator.compare(arr[j - 1], arr[j]) > 0) {
                    int swap = arr[j - 1];
                    arr[j - 1] = arr[j];
                    arr[j] = swap;
                }
            }
        }
    }
}