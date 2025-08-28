package LinkedList;

public class DLL {

    private  Node head;
    public void insertFirst(int val){
        Node node=new Node(val);
        node.next=head;
        node.prev=null;
        if(head!=null){
            head.prev=node;
        }
        head=node;
    }

    public void insertLast(int val){
        Node node=new Node(val);
        Node last=head;
        if(head==null){
            node.prev=null;
            head=node;
            return ;
        }
        while(last.next!=null){
            last=last.next;
        }
        last.next=node;
        node.prev=last;
    }
    public void insert(int after,int val){
        Node p=find(after);
        if(p==null){
            System.out.println("node does ot exist");
            return;
        }
        Node node=new Node(val);
        node.next=p.next;
        p.next=node;
        node.prev=p;
        if(node.next!=null){
            node.next.prev=node;
        }
    }
    public int Firstdelete(){
        if(head==null){
            System.out.println("it is empty");
            return -1;
        }
        int valdel=head.val;
        head=head.next;
        if(head!=null){
            head.prev=null;
        }
        return valdel;
    }
    public int Lastdelete(){
        if(head==null){
            System.out.println("empty");
            return -1;
        }
        if(head.next==null){
            int valdel=head.val;
            head=null;
            return valdel;
        }
        Node last=head;
        while(last.next!=null){
            last=last.next;
        }
        int valdel=last.val;
        last.prev.next=null;
        return valdel;
    }
    public int delete(int index){
        if(head==null || index<1){
            System.out.println("List is empty or invalid");
        }
        Node temp=head;
        if(index==1){
            int valldele=temp.val;
            head=temp.next;
            if(head!=null){
                head.prev=null;
            }
            return valldele;
        }
        if(index==0){
            return Firstdelete();
        }
        for(int i=0;temp!=null && i<index;i++){
            temp=temp.next;
        }
        if(temp==null){
            System.out.println("index out of bound");
            return -1;
        }
        int valldele=temp.val;
        if(temp!=null){
            temp.next.prev=temp.next;
        }
        if(temp.prev!=null){
            temp.prev.next=temp.next;
        }
        return valldele;
    }
    public Node find(int val){
        Node node=head;
        while(node !=null){
            if(node.val==val){
                return node;
            }
            node=node.next;
        }
        return null;
    }
    public void display_rev(){
        Node node=head;
        Node last=null;
        while(node!=null){
            System.out.print(node.val+"->");
            last=node;
            node=node.next;
        }
        System.out.println("END");
        System.out.println("print in reverse");
        while(last!=null){
            System.out.print(last.val+"->");
            last=last.prev;
        }
        System.out.println("START");

    }
    private class Node{
        int val;
        Node next;
        Node prev;

        //constructor
        public Node(int val){
            this.val=val;
        }
        public Node(int val,Node next,Node prev){
            this.val=val;
            this.next=next;
            this.prev=prev;
        }
    }
}
