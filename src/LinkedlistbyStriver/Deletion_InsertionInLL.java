package LinkedlistbyStriver;

class Node3{
    int data;
    Node next;
    Node3(int data1){
        this.data=data1;
    }
    Node3(Node next1,int data1){
        this.data=data1;
        this.next=next1;
    }
}
public class Deletion_InsertionInLL {
    private static Node arrtoliste(int[] arr){
        Node head=new Node(arr[0]);
        Node mover=head;
        for(int i=1;i<arr.length;i++){
            Node temp=new Node(arr[i]);
            mover.next=temp;
            mover=temp;
        }
        return head;
    }
    private static Node deletehead(Node head){
        if(head==null) return head;
        head=head.next;
        return head;
    }
    private static void display(Node head){
        while(head!=null){
            System.out.print(head.data+"-->");
            head=head.next;
        }
    }
    private static Node deletelast(Node head){
        if(head==null || head.next==null){
            return null;
        }
        Node temp=head;
        while(temp.next.next!=null){
            temp=temp.next;
        }
        temp.next=null;
        return head;
    }
    private static Node delete_K_ele(Node head,int k){
        if(head==null){
            return null;
        }
        if(k==1){
            Node temp=head;
            head=head.next;
            return head;
        }
        int c=0;
        Node temp=head;
        Node prev=null;
        while(temp!=null){
            c++;
            if(c==k){
                prev.next=prev.next.next;
                break;
            }
            prev=temp;
            temp=temp.next;
        }
        return head;
    }
    private static Node deleteEle(Node head,int ele){
        if(head==null) return null;
        if(head.data==ele){
            Node temp=head;
            head=head.next;
            return head;
        }
        Node temp=head;
        Node prev=null;
        while(temp!=null){
            if(temp.data==ele){
                prev.next=prev.next.next;
                break;
            }
            prev=temp;
            temp=temp.next;
        }
        return head;
    }
    private static Node InsertHead(Node head,int val){
        Node temp=new Node(val,head);
        return temp;
    }
    private static Node InsertLAst(Node head,int val){
        if(head==null){
            Node temp=new Node(val);
            return temp;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        Node newnode=new Node(val);
        temp.next=newnode;
        return head;
    }
    private static Node InsertKele(Node head,int k,int val){
        if(head==null){
           if(k==1){
               Node temp=new Node(val);
               return temp;
           }
        }
        if(k==1){
            Node temp=new Node(val,head);
            return temp;
        }
        Node temp=head;
        int c=0;
        while(temp!=null){
            c++;
            if(c==k-1){
                Node newnode=new Node(val);
                newnode.next=temp.next;
                temp.next=newnode;
                break;
            }
            temp=temp.next;
        }
        return head;
    }
    private static Node InsertBforeX(Node head,int ele,int val){
        if(head==null){
            return null;
        }
        if(head.data==val){
            return new Node(ele,head);
        }
        Node temp=head;
        while(temp.next!=null){
            if(temp.next.data==val){
                Node x=new Node(ele,temp.next);
                temp.next=x;
                break;
            }
            temp=temp.next;
        }
        return head;
    }
    public static void main(String[] args) {
        int[] arr={12, 3,4,6};
        Node head=arrtoliste(arr);
//        head=deletehead(head);
//        display(head);
//        System.out.println();
//        head=deletelast(head);
//        display(head);
//        head=delete_K_ele(head,3);
//        display(head);
//        head=deleteEle(head,12);
//        display(head);
//        head=InsertHead(head,100);
//        display(head);
//        head=InsertLAst(head,45);
//        display(head);
//        head=InsertKele(head,2,333);
//        display(head);
        head=InsertBforeX(head,100,4);
        display(head);
    }
}
