import java.util.Scanner;

public class Whillee {
    public static void main(String[] args) {
        // int i=1;
        // while (i<=10) {
        //   System.out.print(i+" ");
        //   i++;
        // }

        // int i=1;
        // while (i<=10) {
        //     System.out.println("Hello Jaish.....!"+i);
        //     i++;
        // }

        //Do While 

        // int i=1;
        // do{
        //     System.out.println("Good Morning...!!"+i);
        //     i++;
        // }while(i<=10);

        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count =0;
        while (n!=0) {
            n=n/10;
            count++;
        }
        System.out.println(count);
    }
}
