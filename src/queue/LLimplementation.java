package queue;

public class LLimplementation {
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val=val;
        }
    }
    public static class LLNode{
       Node head=null;
        Node tail=null;
        int size=0;

        public void add(int val){
            Node temp=new Node(val);
            if(size==0){
                head=tail=temp;
            }else{
                tail.next=temp;
                tail=temp;
            }
            size++;
        }
        public int pop(){
            if(size==0) return -1;
            int x=head.val;
            head=head.next;
            size--;
            return x;
        }
        public int peek(){
            if(size==0) return -1;
            return head.val;
        }
        public void display(){
            if (head == null) {
                System.out.println("it is empty");
            }
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.val);
                temp=temp.next;
            }
            System.out.println();
        }

    }
    public static void main(String[] args) {
        LLNode q=new LLNode();
        q.display();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.display();
        System.out.println(q.peek());
        q.pop();
        q.display();
    }
}
