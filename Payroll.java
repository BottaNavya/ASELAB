
import java.util.*;

public class Payroll{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int days=sc.nextInt();
        int n=sc.nextInt();
        int partial_days=sc.nextInt();
        int unusedvariable=sc.nextInt();
        System.out.println(fulldays(n)+partialdays(partial_days));

    }
    public static int fulldays(int n){
        return n*1000;
    }
    public static int partialdays(int partial_days){
        return partial_days*500;
    }
}