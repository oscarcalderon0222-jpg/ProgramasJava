import java.util.Scanner;

public class ConversionMetros {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad en metros: ");
        double metros = sc.nextDouble();

        double pies = metros * 3.28084;
        double pulgadas = metros * 39.3701;
        double centimetros = metros * 100;

        System.out.println("\nConversiones:");
        System.out.println(metros + " metros equivalen a " + pies + " pies.");
        System.out.println(metros + " metros equivalen a " + pulgadas + " pulgadas.");
        System.out.println(metros + " metros equivalen a " + centimetros + " centímetros.");

        sc.close();
    }
}
