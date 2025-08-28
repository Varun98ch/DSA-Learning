package Stack;
//import java.util.Queue;
public class queue_using_array {
    public static void main(String[] args){
        Queue q=new Queue(6);
        q.push(5);
        q.push(3);
        System.out.println(q.pop());
    }
}
class  Queue{
    private int que[];
    private int s,e,currsize,maxsize;
    public Queue() {
        this(16);
    }
    public Queue(int maxsize){
        this.maxsize=maxsize;
        que=new int[maxsize];
        s=-1;
        e=-1;
        currsize=0;
    }
    void push(int x){
        if(currsize==maxsize){
            return ;
        }
        if(currsize==0){
            s=0;
            e=0;
        }else{
            e=(e+1)%maxsize;
        }
        que[e]=x;
        currsize++;
    }
    int pop(){
        if(currsize==0){
            return -1;
        }
        int ele =que[s];
        if(currsize==1){
            s=-1;
            e=-1;
        }else{
            s=(s+1)%maxsize;
        }
        currsize--;
        return ele;
    }
    int top(){
        if(currsize==0){
            return -1;
        }
        return que[s];
    }
    int size(){
        return currsize;
    }
}
