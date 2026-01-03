class LinkedList {
    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }
    Node head;
    void insert(int d) {
        Node n = new Node(d);
        if (head == null) head = n;
        else {
            Node t = head;
            while (t.next != null) t = t.next;
            t.next = n;
        }
    }
    void display() {
        Node t = head;
        while (t != null) {
            System.out.print(t.data + " ");
            t = t.next;
        }
    }
    public static void main(String[] args) {
        LinkedList l = new LinkedList();
        l.insert(10);
        l.insert(20);
        l.display();
    }
}
