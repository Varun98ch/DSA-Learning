package recursion;

public class GenerateAllBinaryString {
    public static void main(String[] args) {
        int n=3;
        generatebinaryStirng(n);
    }
    public static void generatebinaryStirng(int n){
        char[] binaryarray=new char[n];
        generatebinarystringhelper(n,binaryarray,0);

    }
    public static void generatebinarystringhelper(int n,char[] binaryarray,int index){
        if(index==n){
            System.out.println(new String(binaryarray));
            return ;
        }
        binaryarray[index]='0';
        generatebinarystringhelper(n,binaryarray,index+1);
        binaryarray[index]='1';
        generatebinarystringhelper(n,binaryarray,index+1);
    }
}
