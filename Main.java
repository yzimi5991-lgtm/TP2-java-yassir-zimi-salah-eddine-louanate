import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.Locale;
public class Main {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.printf("Enter la largueur: ");
        double larg=sc.nextDouble();
        System.out.printf("Enter la longueur: ");
        double longu=sc.nextDouble();
        Rectangle rec=new Rectangle(longu,larg);
        rec.AfficherRectangle();
    }
}