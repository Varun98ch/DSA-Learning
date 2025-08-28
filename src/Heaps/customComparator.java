package Heaps;

import javax.swing.text.Style;
import java.util.Arrays;

//customComparator tells ke comparison kis ke basis pr hoga
class Student implements Comparable<Student> {
    int rno;
    double perc;
    String name;
    Student(int rno,double perc,String name){
        this.rno=rno;
        this.perc=perc;
        this.name=name;
    }
    public int compareTo(Student s){
        return (int) (this.rno-s.rno);
    }
}
public class customComparator {
    public static void print(Student[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i].name+ " ");
            System.out.print(arr[i].perc+ " ");
            System.out.println(arr[i].rno+ " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Student[] s = new Student[4];
        s[0] = new Student(76,89,"Raghav");
        s[1] = new Student(88,78,"Prachi");
        s[2] = new Student(13,95,"Amrit");
        s[3] = new Student(83,50,"Himanshu");
        print(s);
        Arrays.sort(s);
        print(s);
    }
}
