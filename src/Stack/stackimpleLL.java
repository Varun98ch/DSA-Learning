package Stack;

public class stackimpleLL {
    public static void main(String[] args) {
        LLstack st= new LLstack();
        st.push(5);
        st.push(4);
        st.push(7);
        st.push(9);
        System.out.println(st.pop());
  System.out.println(st.peek());
        System.out.println(st.size());
        st.display();
        System.out.println(st.isEmpty());

    }
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val=val;
        }
    }
    public static class LLstack{
        private Node head=null;   //so that we can not able to access node out side the class
        private int size=0;
        void push(int x){
            Node temp=new Node(x);
            temp.next=head;
            head=temp;
            size++;
        }
        void displayrec(Node h){
            if(h==null) return ;
            displayrec(h.next);
            System.out.print(h.val);
        }
        void display(){
            displayrec(head);
            System.out.println();
        }
        void displayrev(){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.val);
                temp=temp.next;
            }
            System.out.println();
        }
        int size(){ //getter
            return size;
        }
        int pop(){
            if(head==null) return -1;
            int x=head.val;
            head=head.next;
            size--;
            return x;
        }
        int peek(){
            if(head==null) return -1;
            return head.val;
        }
        boolean isEmpty(){
            if(size==0) return true;
            return false;
        }
    }
}
