import java.util.Scanner;

public class CambioMoneda {

    public static double conversionALas8AM(double cantidad, double tasa8AM) {
        return cantidad * tasa8AM;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad en dólares: ");
        double dolares = sc.nextDouble();

        System.out.print("Ingrese la tasa de cambio a las 8:00 AM: ");
        double tasa8AM = sc.nextDouble();

        double resultado = conversionALas8AM(dolares, tasa8AM);

        System.out.println(dolares + " USD equivalen a " + resultado + " en moneda local a las 8:00 AM.");

        sc.close();
    }
}
