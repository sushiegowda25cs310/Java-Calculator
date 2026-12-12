import java.util.Scanner;
public class Calculator{
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int choice,val1,val2;
        do{
            System.out.println("The calci operations");
            System.out.println("1.Add\t2.Sub\t3.Quot\t4.Rem\t5.Prod");
            System.out.println("Enter your choice:");
            choice=s.nextInt();
            System.out.println("Enter val1:");
            val1=s.nextInt();
            System.out.println("Enter val2:");
            val2=s.nextInt();
            switch(choice) {
                case 1:
                    System.out.println("the values are added and their result is below"+(val1 + val2));
                    break;
                case 2:
                    System.out.println("the values are added and their result is below"+( val1 - val2));
                    break;
                case 3:
                    System.out.println("the values are added and their result is below"+( val1 / val2));
                    break;
                case 4:
                    System.out.println("the values are added and their result is below" +(val1 % val2));
                    break;
                case 5:
                    System.out.println("the values are added and their result is below"+(val1 * val2));
                    break;
            }
        }while(choice!=5);
    }
}
