import java.util.Scanner;
public class area{
    public static void main (String[] args){
        double length=0;
        double breadth=0;
        double area=0;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter length=");
        length=sc.nextDouble();
        System.out.print("enter breadth=");
        breadth=sc.nextDouble();
        System.out.println("Area of the rectangle ="+length*breadth);
        area=length*breadth;
        System.out.println(area );
        sc.close();
    }
}