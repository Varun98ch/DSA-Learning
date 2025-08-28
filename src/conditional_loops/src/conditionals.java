package conditional_loops.src;

public class conditionals {
    public static void main(String[] args){
        int salary=25000;
        if(salary<10000){
            salary=salary+1000;
        }
        else{
            salary=salary-1000;
        }
        System.out.println(salary);
    }
}