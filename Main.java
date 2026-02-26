public class Main {
    public static void main(String[] args) {

        ArrayQueue q = new ArrayQueue(5);

        q.enqueue(new Node(1));
        q.enqueue(new Node(2));
        q.enqueue(new Node(3));
        q.enqueue(new Node(4));
        q.enqueue(new Node(5));

        System.out.println("Hàng đợi ban đầu:");
        q.print();

        q.dequeue();
        q.dequeue();

        System.out.println("Sau khi dequeue 2 phần tử:");
        q.print();

        q.enqueue(new Node(6));
        q.enqueue(new Node(7));

        System.out.println("Sau khi enqueue thêm:");
        q.print();
    }
}