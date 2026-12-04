public class Recur {

    public static int addBackwards(int num)
    {
        if (num==0){
             System.out.println("Da ze");
            return 0;
        }
        else{
            return num + addBackwards(num-1);
        }
        
    }

    public static int Factorial(int num2)
    {
        if (num2==0){
             System.out.println("Da ze");
            return 1;
        }
        else{
            return num2 * Factorial(num2-1);
        }
        
    }
    public static int Fibonacci(int num3)
    {
        if (num3==0)
        {return 0;}
        else if(num3==1)
            {return 1;}
        else{
          return Fibonacci(num3-1) + Fibonacci(num3-2);
        }

    }



    public static void main(String[] args) {
        System.out.println("Call to addBackwards..." + addBackwards(5));
        System.out.println("Call to Factorial..." + Factorial(5));
        for(int a=0;a<=5;a++)   
        {System.out.println(Fibonacci(a));

         }    



    }

        // public static void sayHi(int x)
    // {
    //    if(x==0){
    //     System.out.println("Now to countdown");
    //     return;
    //    }
    //    else{
    //    System.out.println("Hi");
    //    sayHi(--x);
    //    }

    // }

    // public static void countdown(int n)
    // {
    //     if(n==0)
    //     {
    //         System.out.println("\ndone ze");
    //         return;
        
    //     }
    //     else{
    //         System.out.print(n + " ");
    //         countdown(--n);
    //     }


    // }
    // public static void main(String[] args) {
        // sayHi(1);
        // countdown(10);








    // }
}
