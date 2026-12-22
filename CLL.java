public class CLL {

    private Node head;
    private Node tail;
    public int size;

    public class Node{
        private int value;
        private Node next;

        public Node(int value)
        {
            this.value=value;
        }
    }

    public void insert(int val)
    {
        Node node = new Node(val);
        if(head==null)
        {
            head=node;
            tail=node;
            return;
        }

        tail.next=node;
        node.next=head;
        tail=node;

    }
    public void display()
    {
        Node temp = head;
        if(head!=null)
        {
            do
            {
                System.out.print(temp.value+"->");
                temp=temp.next;
            }while(temp!=head);
            System.out.println("END");
        }
        
    }
    public static void main(String[] args) {
        CLL list=new CLL();
        list.insert(15);
        list.insert(30);
        list.insert(45);
        list.insert(60);
        list.display();
    }
}
