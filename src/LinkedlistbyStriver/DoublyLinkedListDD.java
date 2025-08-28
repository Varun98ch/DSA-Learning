package LinkedlistbyStriver;

class Noded{
    int data;
    Noded next;
    Noded back;
    Noded(int data1,Noded next1,Noded back1){
        this.data=data1;
        this.next=next1;
        this.back=back1;
    }
    Noded(int data1){
        this.data=data1;
        this.next=null;
        this.back=null;
    }
}


public class DoublyLinkedListDD {
    private static Noded displays(Noded head){
        Noded temp=head;
        while(temp!=null){
            System.out.print(temp.data+"--->");
            temp=temp.next;
        }
        return head;
    }
    private static Noded arrtoDDL(int[] arr){
        Noded head=new Noded(arr[0]);
        Noded back=head;
        for(int i=1;i<arr.length;i++){
            Noded temp=new Noded(arr[i],null,back);
            back.next=temp;
            back=temp;
        }
        return head;
    }
    private static Noded Deletehead(Noded head){
        if(head==null || head.next==null){
            return null;
        }
        Noded prev=head;
        Noded back=null;
        head=head.next;
        head.back=null;
        prev.next=null;
        return head;
    }
    private static Noded Deletelast(Noded head){
        Noded tail=head;
        while(tail.next!=null){
            tail=tail.next;
        }
        Noded prev=tail.back;
        prev.next=null;
        tail.back=null;
        return head;
    }
    private static Noded DeleteKthelement(Noded head,int k){
         if(head==null) return null;
         int cnt=0;
         Noded temp=head;
         while(temp!=null){
             cnt++;
             if(cnt==k) break;
             temp=temp.next;
         }
         Noded prev=temp.back;
         Noded front=temp.next;
         if(prev==null && front==null){
             return null;
         }else if(prev==null){
             return Deletehead(head);
         }else if(front ==null){
             return Deletelast(head);
         }else{
             prev.next=front;
             front.back=prev;
             temp.next=null;
             temp.back=null;
             return head;
         }
    }
    private static void DeleteNode(Noded temp){
        Noded prev= temp.back;
        Noded front=temp.next;
        if(front==null){  // mean it is at tail
            prev.next=null;
            temp.back=null;
            return;
        }
        prev.next=front;
        front.back=prev;
        temp.next=null;
        temp.back=null;
    }
    private static Noded InsertBeforehead(Noded head,int val){
        Noded newnode=new Noded(val,head,null);
        head.back=newnode;
        return newnode;
    }
    private static Noded InsertBerforeTail(Noded head,int val){
        if(head.next==null){
            return InsertBeforehead(head,val);
        }
        Noded tail=head;
        while(tail.next!=null){
            tail=tail.next;
        }
        Noded prev=tail.back;
        Noded newnode=new Noded(val,tail,prev);
        prev.next=newnode;
        tail.back=newnode;
        return head;
    }
    private static Noded InsertbeforeKthNode(Noded head,int k,int val){
        if(k==1){
            return InsertBeforehead(head,val);
        }
        Noded temp=head;
        int c=0;
        while(temp!=null){
            c++;
            if(c==k){
                break;
            }
            temp=temp.next;
        }
        Noded prev=temp.back;
        Noded newnode=new Noded(val,temp,prev);
        prev.next=newnode;
        temp.back=newnode;
        return head;
    }
    private static void InsertBeforeGivenNode(Noded node,int val){
        Noded prev=node.back;
        Noded newnode=new Noded(val,node,prev);
        prev.next=newnode;
        node.back=newnode;
    }
    public static void main(String[] args) {
        int[] arr={12,3,6,4};
        Noded head=arrtoDDL(arr);
        //displays(head);
//        head=Deletehead(head);
//        displays(head);
//        head=Deletelast(head);
//        displays(head);
//        head=DeleteKthelement(head,2);
//        displays(head);
//        DeleteNode(head.next.next);      //void do not require return statemnet   // in this we will never be asked for head in argument
//        displays(head);
//        head=InsertBeforehead(head,99);
//        displays(head);
//        head=InsertBerforeTail(head,34);
//        displays(head);
//        head=InsertbeforeKthNode(head,3,400);
//        displays(head);
        InsertBeforeGivenNode(head.next.next,55);
        displays(head);
    }
}
