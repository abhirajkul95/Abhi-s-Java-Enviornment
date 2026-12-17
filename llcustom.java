public class llcustom{

   private Node head;
   private Node tail;

   private int size;

   public llcustom()
   {
      this.size=0;
   }

   private class Node{

      private int value;
      private Node next;

      public Node(int value)
      {
         this.value=value;
      }

      public Node(int value,Node next)
      {
         this.value=value;
         this.next=next;
      }
   }

   public void insertfirst(int val)
   {
      Node node = new Node(val);
      node.next=head;
      head=node;
      if(tail==null)
      {
         tail=head;
      }
      size+=1;
   }

   public void insertlast(int val)
   {
      if(tail==null)
      {
         insertfirst(val);
         return;
      }
      Node node = new Node(val);
      tail.next=node;
      tail=node;
      size+=1;

   }

   public void insert(int val,int index)
   {
      if(index==0)
      {
         insertfirst(val);
         return;
      }
      if(index==size)
      {
         insertlast(val);
         return;
      }

      Node temp=head;
      for(int i=0;i<index;i++)
      {
         temp=temp.next;
      }
      Node node = new Node(val,temp.next);
      temp.next=node;
   
   }

   public void display()
   {
      Node temp = head;
      while(temp!=null)
      {
         System.out.print(temp.value + "->");
         temp=temp.next;
      }
      System.out.print("END");
   }

   public int DeleteFirst()
   {  int val=head.value;
      head=head.next;
      if(tail==null)
      {
         head=null;
      }
      size--;
     return val;
      
   }



   public Node get(int index)
   {
      Node node = head;
      for(int i=0;i<index;i++)
      {
         node=node.next;
      }

      return node;
   }

   public int DeleteLast()
   {
      int val=tail.value;

      Node Secondlast = get(size-2);
      tail=Secondlast;
      tail.next=null;
      size--;
      return val;
   }

   public int Delete(int index)
   {
      if(index==0)
      {
         DeleteFirst();
         
      }

      if(index==size-1)
      {
         DeleteLast();
      }

      Node prev=get(index-1);

      int val=prev.next.value;

      prev.next=prev.next.next;

      return val;

   }
   public static void main(String[] args) {
      llcustom list= new llcustom();
      list.insertfirst(30);
      list.insert(45,1);
      list.insert(60,2);
      list.insertlast(75);
      list.insertlast(90);
      System.out.println(list.Delete(3));
      list.display();
   }
}

