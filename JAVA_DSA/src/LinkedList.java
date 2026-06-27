public class LinkedList {
    Node head;
    //private LinkedList next;

    class Node{
        Node next;
        int data;
        Node(int data){
            this.data=data;
            next=null;
        }
    }
    LinkedList(){
        head=null;
    }
    public void insertAtBegining(int data){
        if(head==null){
            Node node=new Node(data);
            head=node;
        }
        else{
            Node node=new Node(data);
            node.next=head;
            head=node;
        }
    }
    public void insertAtEnd(int data){
        if(head==null){
            Node node=new Node(data);
            head=node;
        }
        else{
            Node temp=head;
            while(temp.next!=null){
                temp=temp.next;
            }
            Node node=new Node(data);
            temp.next=node;
        }
    }
    public void insert(int data){
        if(head==null){
            insertAtBegining(data);
        }
        else{
            Node temp=head;
            while(temp.next!=null){
                temp=temp.next;
            }
            Node node=new Node(data);
            temp.next=node;
        }
    }
    public void insertATPosition(int data,int pos){
        if(pos==0){
            insertAtBegining(data);
            return;
        }
        Node temp=head;
        for(int i=1;i<pos;i++){
            temp=temp.next;
        }
        Node node=new Node(data);
        node.next=temp.next;
        temp.next=node;
    }
    public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public void reverse(){
        Node current=head;
        Node prev=null;
        while(current!=null){
            Node next=current.next;
            current.next=prev;
            prev=current;
            current=next;
        }
        head=prev;
        display();
    }
}
