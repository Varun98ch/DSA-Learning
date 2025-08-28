package LinkedlistbyStriver;

class Node1{
    int data;
    Node next;;
    Node1(int data1){

        this.data=data1;
    }
    Node1(int data1,Node next1){
        this.data=data1;
        this.next=next1;
    }
}
public class arrtoLL {
    public static void main(String[] args) {
        int[] arr={12,3,4,6};
        Node head=arrtolist(arr);
        System.out.println(head.data);
    }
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
}
