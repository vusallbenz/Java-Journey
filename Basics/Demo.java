import java.util.Scanner;

public class Demo{
    public static void main(String[] args) {
        // * Exercise 1
        Scanner sc = new Scanner(System.in);
        // Integer integer = Integer.parseInt(args[0]);
        // Integer integer1 = sc.nextInt();
        // System.out.println(integer + integer1);
        // sc.close();

        // System.out.println();

        // * Exercise 2

        // Integer i = Integer.parseInt(args[0]);
        // Integer i2 = Integer.parseInt(args[1]);

        // System.out.printf("%d %d %d %d %d", i+i2, i-i2, i*i2, i/i2, i%i2);

        // * Exercise 3

         Integer time = sc.nextInt();
        int hour = time / 3600;
        int minute = (time % 3600) / 60;
        int second = (time % 3600) % 60;
        System.out.println(hour + "/" + minute + "/" + second);

        // * Exercise 7

        //System.out.println(findFactorial(0));

        sc.close();
    }

    public static Integer findFactorial(Integer i){

        if(i==0 || i==1) return 1;
        return i * findFactorial(i-1);
    }

}
/*
  ass
  *aaaa 
  !This exercises belong to Week 1 and 2
  ?aa
 */
