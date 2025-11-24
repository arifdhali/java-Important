
class CustomArrayList<A> {

    private A[] element;
    private int size;

    private static final int INITIAL_CAPACITY = 10;

    @SuppressWarnings("unchecked")
    public CustomArrayList() {
        // storing the init capacity
        element = (A[]) new Object[INITIAL_CAPACITY];
    }

    @SuppressWarnings("unchecked")
    private void ensureCapacity(int minCapacity) {
        int oldCapacity = element.length;

        if (minCapacity > oldCapacity) {
            int newCapacity = oldCapacity + (oldCapacity >> 1);

            A[] newArr = (A[]) new Object[newCapacity];
            System.arraycopy(element, 0, newArr, 0, size);

            element = newArr;

            System.out.println("Resized from " + oldCapacity + " to " + newCapacity);
        }
    }

    public void add(A value) {
        ensureCapacity(size + 1);
        element[size++] = value;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {

            throw new ArrayIndexOutOfBoundsException(
                    "Index " + index + " is out of bounds (size = " + size + ")"
            );
        }
    }

    public A get(int index) {
        checkIndex(index);
        return element[index];
    }

    public void set(int index, A value) {
        checkIndex(index);
        element[index] = value;
    }

    public int size() {
        return size;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(element[i]);
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}

class CustomOnes {

    public static void main(String[] args) {

        CustomArrayList<Integer> ca = new CustomArrayList<>();

        for (int i = 0; i < 5; i++) {
            ca.add(i + 1);
        }

        System.out.println("Size: " + ca.size());
        System.out.println("Data: " + ca);
    }
}
