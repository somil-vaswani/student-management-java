class Node{
    int val;
    Node next;
    Node(int x){
        this.val=x;
    }
}
public class MyLinkedList {
    
    private static  Node head;
    
    private void ReverseLinkedListList(Node h){
        if(h==null){
            return;
        }
        ReverseLinkedListList(h.next);
        System.out.print(h.val+" ");
    }

    void ReverseLinkedList(){
        ReverseLinkedListList(head);
        System.out.println();
    }
    public static void main(String[] args) {
        Node hea=new Node(4);
        Node hea1=new Node(14);
        Node hea2=new Node(24);
        Node hea3=new Node(34);
        hea.next=hea1;
        hea1.next=hea2;
        hea2.next=hea3;
        new MyLinkedList().ReverseLinkedListList(hea);
    }
}