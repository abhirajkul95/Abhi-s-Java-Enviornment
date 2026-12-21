public class dll {

    private int size;
    private Node head;
    private Node tail;

    public dll() {
        this.size = 0;
    }

    public class Node {
        private int value;
        private Node next;
        private Node prev;

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node next, Node prev) {
            this.value = value;
            this.next = next;
            this.prev = prev;
        }
    }

    public void insertfirst(int val) {
        Node node = new Node(val);
        node.next = head;
        node.prev = null;

        if (head != null) {
            head.prev = node;
        }

        head = node;

        if (tail == null) {
            tail = head;
        }

        size += 1;
    }

    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value + "<=>");
            temp = temp.next;
        }
        System.out.println("END");

        Node node = tail;
        while (node != null) {
            System.out.print(node.value + "<=>");
            node = node.prev;
        }
        System.out.println("START");
    }

    public void insertlast(int val)
    {
        Node node =new Node(val);
       if(tail==null)
       {
        insertfirst(val);
        return;
       }

        tail.next=node;
        node.prev=tail;
        tail=node;
        size=size+1;
    }
    public static void main(String[] args) {
        dll list = new dll();
        list.insertlast(15);
        list.insertlast(30);
        list.insertlast(45);
        list.insertlast(60);
        list.insertlast(75);
        list.insertlast(90);
        list.display();
    }
}

