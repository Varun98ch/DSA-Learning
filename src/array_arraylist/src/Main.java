package array_arraylist.src;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // SYNTAX
        //datatype[] variable_name = new datatype[size];
        //Store 5 roll no:
        int[] roll=new int[5];
        //datatype refvariable   creating the object in heap memory
        // or directly
        int[] roll2 = {23,4,5,6,12};

//        int[] roll3;  //declaration of roll3 array is getting defined in the stack
//        ros = new int[];  //initialization:actually here object is being creatd

        int[] arrs=new int[5];
        System.out.println(arrs[1]);

        String[] var=new String[4];
        System.out.println(var[2]);


    }
}

//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner var = new Scanner(System.in);
//        int[] arrys=new int[5];
//        System.out.print("enter values");
//        for(int i=0 ; i<arrys.length ; i++){
//            arrys[i] =var.nextInt();
//        }
//        for(int i=0 ; i<arrys.length ; i++){
//            System.out.print(arrys[i]+" ");
//        }
//        for (int i = 0; i < arrys.length; i++) {
//            System.out.print(arrys[i]+" ");
//        }
//    }
//}
