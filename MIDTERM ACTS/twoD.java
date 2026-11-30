import java.util.Scanner;

public class twoD {
    public static void main(String[] args) {
     int N = 0;
     int A = 0;
     int B = 0;
     int AS = 0;
     int SA = 0;
     int twod[][] = {     //C
                         {10,20,30},
       /* R */           {40,50,60},
                         {70,80,90}
                      };
    
     
     Scanner scanner = new Scanner(System.in);
  
   
    
      
   System.out.println("Enter the values of 2d array: ");
        
        for(int ctr1=0;ctr1<twod.length;++ctr1){
        for(int ctr2=0;ctr2<twod[ctr1].length;++ctr2){
        twod[ctr1][ctr2] = scanner.nextInt();


     }
    }
     
     for(int ctr1=0;ctr1<twod.length;++ctr1)
     N += twod[ctr1][0]; 
     for(int ctr1=0;ctr1<twod.length;++ctr1)
     A += twod[ctr1][1]; 
     for(int ctr1=0;ctr1<twod.length;++ctr1)
     B += twod[ctr1][2];
    
     
     
     for(int ctr1=0;ctr1<twod.length;++ctr1)
     {AS += twod[ctr1][ctr1];}
     


    
     for(int ctr1=0;ctr1<twod.length;++ctr1) { 
     SA += twod[ctr1][2-ctr1];}

     
    for(int r= 0;r<twod.length;r++)
    {
       for(int c=0;c<twod[r].length;c++)
       {
        //System.out.println("Grades["+r+"]["+c+"]:" + matrix1[r][c]);   
          System.out.printf("%5d", twod[r][c]);  
       }
      System.out.println("\n");  
    }   




    System.out.print("Column sum " + N );
    System.out.print("   " + A);
    System.out.println("   " + B);
    System.out.println("Diagonal sum 1: " + AS);
    System.out.println("Diagonal sum 2: " + SA);      
       
    }
}


