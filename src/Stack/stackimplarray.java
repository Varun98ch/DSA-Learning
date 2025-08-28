package Stack;

public class stackimplarray {
    public static void main(String[] args) {
        CStack st= new CStack();
        st.push(5);
        st.push(4);
        st.push(7);
        st.push(9);
        System.out.println(st.pop());
        System.out.println(st.peek());
        System.out.println(st.size());
        st.display();
        System.out.println(st.isEmpty());
        System.out.println(st.isFull());
    }
    public static class CStack{
        int[] arr=new int[10];
        int indx=-1;
        void push(int x){
            if(isFull()){
                System.out.println("stack is full");
                return ;
            }
            indx++;
            arr[indx]=x;
        }
        int pop(){
            if(indx==-1) return -1;
            int x=arr[indx];
            indx--;
            return x;
        }
        int peek(){
            if(indx==-1) return -1;
            return arr[indx];
        }
        void display(){
            for(int i=0;i<=indx;i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }
        int size(){
            return indx+1;
        }
        boolean isEmpty(){
            if(indx==-1) return true;
            return false;
        }
        boolean isFull(){
            if(indx==arr.length){
                return true;
            }else{
                return false;
            }
        }
    }

}
