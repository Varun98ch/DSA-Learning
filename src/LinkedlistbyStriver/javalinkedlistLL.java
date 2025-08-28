package LinkedlistbyStriver;

class Node{
    int data;
    Node next;;
    Node(int data1){
        this.data=data1;
    }
    Node(int data1,Node next1){
        this.data=data1;
        this.next=next1;
    }
}

public class javalinkedlistLL {
    public static void main(String[] args) {
        int[] arr={12,3,4,6};
        Node y=new Node(arr[2]);
        System.out.println(y.data);
    }
}
