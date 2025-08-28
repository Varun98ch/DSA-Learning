package function.src;

public class scope {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        String name = "kunal";

        {
            //int a = 78;  //already initialized outside the bolck in the same
            a = 100;  //reassign the origin ref variable to some pther value
            System.out.println(a);
            int c = 99;
            name = "rahul";
            System.out.println(name);
            //values initialized in this block ,will remain in block
        }
        int c = 900;
        System.out.println(a);
        System.out.println(name);
        //System.out.println(c);  //cannot use outside the block


        /////SCOPE IN FOR LOOPS
        for (int i = 0; i < 4; i++) {
            System.out.println(i);
        }

    }
}

