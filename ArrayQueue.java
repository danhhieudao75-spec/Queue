public class ArrayQueue {

    Node[] a;
    int max;
    int first, last;
    int size;

    public ArrayQueue(int max) {
        this.max = max;
        a = new Node[max];
        first = last = -1;
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == max;
    }

    // Thêm phần tử vào cuối hàng đợi
    public void enqueue(Node x) {
        if (isFull()) {
            System.out.println("Hàng đợi đã đầy!");
            return;
        }

        if (isEmpty()) {
            first = 0;
            last = 0;
        } else {
            last = (last + 1) % max;
        }

        a[last] = x;
        size++;
    }

    // Lấy phần tử ra khỏi đầu hàng đợi
    public Node dequeue() {
        if (isEmpty()) {
            System.out.println("Hàng đợi rỗng!");
            return null;
        }

        Node node = a[first];
        a[first] = null;
        first = (first + 1) % max;
        size--;

        if (size == 0) {
            first = last = -1;
        }

        return node;
    }

    public void print() {
        if (isEmpty()) {
            System.out.println("Hàng đợi rỗng");
            return;
        }

        int i = first;
        for (int count = 0; count < size; count++) {
            a[i].printNode();
            i = (i + 1) % max;
        }
        System.out.println();
    }
}