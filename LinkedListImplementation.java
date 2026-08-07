 
public class LinkedListImplementation {
    static class Node {
        int data;
        Node next;
    
        Node(int new_data) {
            data = new_data;
            next = null;
        }
    }
     static  Node head;
    
    void insertAfter(int after,int value){
        Node temp=head;         //1->2->6->9->8   6->5->9
        while(temp!=null){
            if(temp.data==after){
                Node cu=temp.next;
                Node ne=new Node(value);
                temp.next=ne;
                ne.next=cu;
                System.out.println("Insertion completed");
                return;
            }
            temp=temp.next;
        }
        System.out.println("Insertion failed");
    }

    void traverse(){
        Node temp=head;         
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }

    void delete(int value){
        if(head.data==value){
            head=head.next;
            System.out.println("deletion completed");
            return;
        }
        Node temp=head;         
        while(temp.next!=null){
            if(temp.next.data==value){
                temp.next=temp.next.next;
                System.out.println("deletion completed");
                return;
            }
            temp=temp.next;
        }
        System.out.println("deletion failed");
    }

    public static void main(String[] args) {
        LinkedListImplementation ll=new LinkedListImplementation();
        
        Node hea=new Node(4);
        Node hea1=new Node(14);
        Node hea2=new Node(24);
        Node hea3=new Node(34);
        hea.next=hea1;
        hea1.next=hea2;
        hea2.next=hea3;
        head=hea;
        ll.traverse();
        System.out.println();
        ll.insertAfter(4, 5);
        ll.traverse();
        System.out.println();
        ll.delete( 5);
        ll.traverse();
    }
}
