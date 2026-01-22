public class CircularQueue {

    private Node head;
    private Node tail;
    private int size;

    public CircularQueue() {
        head = null;
        tail = null;
        size = 0;
    }


    public void print() {
        if (head == null) {
            System.out.println("Lista vuota");
            return;
        }

        Node current = head;
        for (int i = 0; i < size; i++) {
            System.out.print(current.value + " ");
            current = current.next;
        }
        System.out.println();
    }


    public boolean checkRing() {
        if (head == null || tail == null)
            return false;

        Node current = head;
        for (int i = 0; i < size; i++) {
            if (current == null || current.next == null)
                return false;
            current = current.next;
        }

        return tail.next == head;
    }


    public void removeRange(int start, int end) {

        // Gestione input imperfetti
        if (start < 0) start = 0;
        if (end >= size) end = size - 1;
        if (start > end || head == null) return;

        for (int i = start; i <= end; i++) {
            removeAt(start); // rimuovo sempre in posizione "start"
        }
    }

    private void removeAt(int index) {
        if (size == 0) return;

        if (index == 0) {
            if (size == 1) {
                head = tail = null;
            } else {
                head = head.next;
                tail.next = head;
            }
        } else {
            Node prev = getNodeAt(index - 1);
            Node toRemove = prev.next;
            prev.next = toRemove.next;

            if (toRemove == tail)
                tail = prev;
        }
        size--;
    }


    public void cut(int last) {
        if (last < 0 || last >= size - 1)
            return; // nulla da tagliare

        Node newTail = getNodeAt(last);
        newTail.next = head;
        tail = newTail;

        size = last + 1;
    }


    public Node getPrev(Node n) {
        if (n == null || head == null)
            return null;

        Node current = head;
        for (int i = 0; i < size; i++) {
            if (current.next == n)
                return current;
            current = current.next;
        }
        return null;
    }


    public void newRing(Node n1, Node n2) {

        if (!contains(n1)) {
            addHead(n1);
        }

        if (!contains(n2)) {
            addTail(n2);
        }

        head = n1;
        tail = n2;
        tail.next = head;
    }

    private boolean contains(Node n) {
        if (head == null) return false;

        Node current = head;
        for (int i = 0; i < size; i++) {
            if (current == n)
                return true;
            current = current.next;
        }
        return false;
    }

    private void addHead(Node n) {
        if (head == null) {
            head = tail = n;
            n.next = n;
        } else {
            n.next = head;
            head = n;
            tail.next = head;
        }
        size++;
    }

    private void addTail(Node n) {
        if (head == null) {
            head = tail = n;
            n.next = n;
        } else {
            tail.next = n;
            n.next = head;
            tail = n;
        }
        size++;
    }

    private Node getNodeAt(int index) {
        Node current = head;
        for (int i = 0; i < index; i++)
            current = current.next;
        return current;
    }
}

