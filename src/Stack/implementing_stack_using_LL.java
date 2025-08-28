package Stack;
import java.util.Stack;
public class implementing_stack_using_LL {
    public static void main(String[] args){
        Stack st=new Stack();
        st.push(4);
        st.push(5);

    }
}
class LLstack{
   private class stackNode{
       int data;
       stackNode next;
       stackNode(int d){
           data =d;
           next=null;
       }

   }
}
