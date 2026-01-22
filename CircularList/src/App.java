public class App {
    public static void main(String[] args) {

        CircularQueue cq = new CircularQueue();

        cq.newRing(new Node(1), new Node(3));
        cq.print();
    }
}

