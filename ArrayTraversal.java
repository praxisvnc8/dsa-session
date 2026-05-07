import java.util.Scanner;

public class ArrayTraversal {
    public static void main (String args[]) {
        Scanner sc = new Scanner(System.in);
        int [] Salaries= new int[5];
        
        System.out.println("Enter the Salary one-by-one");
        for(int i = 0; i<Salaries.length; i++) {
            Salaries [i] = sc.nextInt();
        }
        int max = Salaries[0];
        for(int i = 1; i < Salaries.length; i++) {
            if(max<Salaries[i]){
                max = Salaries[i];
            }
        }
        int min = Salaries[0];
        for(int i = 1; i < Salaries.length; i++) {
            if(min > Salaries[i]){
                min = Salaries[i];
            }
        }
        sc.close();
        System.out.println("\nThe maximum salary is: "+ max);
        System.out.println("\n The minimum salary is:" + min);
    }
}
