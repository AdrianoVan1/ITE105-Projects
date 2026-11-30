import java.util.*;


public class meth {
    public static double getAverage(double gr1, double gr2, double gr3) 
    {
    double ave = (gr1+gr2+gr3)/3;
    return ave;
    }

    public static String getRemarks(double ave)
    {
        if (ave>=60){
            return "Passed";
        }
        else{
            return "Failed";
        }
    }

        public static void studInfo(String stun, String stun1, String stun2, String stun3)
    {
        String aa = stun;
        String ba = stun1;
        String ca = stun2;
        String da = stun3;
        System.out.println("------------------------");
        System.out.println("Student Number   :"+ aa);
        System.out.println("Student Name     :" + ba);
        System.out.println("Course           :"+ ca);
        System.out.println("Year Level       :"+ da);
        System.out.println("------------------------");
        
    }

        public static String getEquiv(double equal)
    {
       
       if (equal>=90){ 
       return "A";
    }
       else if (equal>=83 && equal<90){
        return "B";
       }

       else if (equal>=75 && equal<83){
        return "C";
       }

       else if (equal>=60 && equal<75){
        return "D";
       }

       else {
        return "F";
       }

        
    }
    
        public static void displayGrades(double g1, double g2, double g3)
    {    
        System.out.println("Grade 1       : "+ g1);
        System.out.println("Grade 2       : "+ g2);
        System.out.println("Grade 3       : "+ g3);

    }

    public static void displayResult(double tempAve)
    {
        double a = tempAve;
        String b = getEquiv(a);
        String remarks = getRemarks(a);
        System.out.println("------------------------");
        System.out.println("Average is "+ a);
        System.out.println("Letter Grade is: " + b);
        System.out.println("Remarks is "+ remarks);
        System.out.println("------------------------");
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Grade 1: ");
        double grade1 = sc.nextDouble();
        System.out.print("Enter Grade 2: ");
        double grade2 = sc.nextDouble();
        System.out.print("Enter Grade 3: ");
        double grade3 = sc.nextDouble();
        
        Scanner scd = new Scanner(System.in);
        System.out.print("Student Name: ");
        String name = scd.nextLine();        
        System.out.print("Student Number: ");
        String StudN = scd.nextLine();
        System.out.print("Course: ");
        String course = scd.nextLine();
        System.out.print("Year Level: ");
        String YearLev = scd.nextLine();                
        double a = getAverage(grade1,grade2,grade3);
        studInfo(name,StudN,course,YearLev);
        getEquiv(a);
        displayGrades(grade1,grade2,grade3);
        displayResult(a);
        

        
    }
        
    
}
