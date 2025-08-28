package LinkedlistbyStriver;

class Node2{
    int data;
    Node next;;
    Node2(int data1){
        this.data=data1;
    }
    Node2(int data1,Node next1){
        this.data=data1;
        this.next=next1;
    }
}
public class TraversalinLinkedList {
    private static Node arrtolist(int[] arr){
        Node head=new Node(arr[0]);
        Node mover=head;
        for(int i=1;i<arr.length;i++){
            Node temp=new Node(arr[i]);
            mover.next=temp;
            mover=temp;
        }
        return head;
    }
    private static int length(Node head){
        int c=0;
        Node temp=head;
        while(temp!=null){
            temp=temp.next;
            c++;
        }
        return c;
    }
    private static Boolean checkifpresent(Node head,int val){
        Node temp=head;
        while(temp!=null){
            if(temp.data==val){
                return true;
            }
            temp=temp.next;
        }
        return false;
    }
    public static void main(String[] args) {
        int[] arr={12,3,4,6};
        Node head=arrtolist(arr);
        Node temp=head;
        System.out.println(length(head));
        System.out.println(checkifpresent(head,40));
        while(temp!=null){
            System.out.print(temp.data+"--->");
            temp=temp.next;
        }
    }
}
