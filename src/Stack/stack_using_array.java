package Stack;

import java.util.Stack;

public class stack_using_array {
    public static void main(String[] args){
        Stack st=new Stack();
        st.push(5);
        st.push(4);
        st.push(7);
        System.out.println(st.peek());
        System.out.println(st.size());
        System.out.println(st.pop());
        System.out.println(st.size());
        System.out.println(st.peek());
    }
}
class stack{
    int size=10000;
    int[] arr=new int[size];
    int top=-1;
    void push(int x){
        top++;
        arr[top]=x;
    }
    int pop(){
        int x=arr[top];
        top=top-1;
        return x;
    }
    int top(){
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1; // Return an invalid value if the stack is empty
        }
        return arr[top];
    }
    int size(){
        return top+1;
    }
}
