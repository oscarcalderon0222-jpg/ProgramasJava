import java.util.Scanner;

public class CambioMoneda_ {

   
    public static double conversionALas8AM(double cantidad, double tasa8AM) {
        return cantidad * tasa8AM;
    }

    public static double conversionAlMediodia(double cantidad, double tasa8AM) {
        double tasaMediodia = tasa8AM * 0.90; 
        return cantidad * tasaMediodia;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad en dólares: ");
        double dolares = sc.nextDouble();

        System.out.print("Ingrese la tasa de cambio a las 8:00 AM: ");
        double tasa8AM = sc.nextDouble();

        
        double resultado8AM = conversionALas8AM(dolares, tasa8AM);
        double resultado12PM = conversionAlMediodia(dolares, tasa8AM);

        System.out.println("\nResultados:");
        System.out.println(dolares + " USD equivalen a " + resultado8AM + " en moneda local a las 8:00 AM.");
        System.out.println(dolares + " USD equivalen a " + resultado12PM + " en moneda local al mediodía.");

        sc.close();
    }
}
