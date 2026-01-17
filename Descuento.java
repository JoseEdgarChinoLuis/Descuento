import java.util.Scanner;
public class Descuento {
    public static void main(String [] args){
        Scanner scanner = new Scanner(System.in);
        final double DESCUENTO = .10;

        double precio1, precio2, precio3, precio4, precio5, resultado, totalDescuento;

        System.out.println("Producto 1");
        precio1 = scanner.nextDouble();

        System.out.println("Prodicto 2");
        precio2 = scanner.nextDouble();

        System.out.println("Producto 3");
        precio3 = scanner.nextDouble();

        System.out.println("Producto 4");
        precio4 = scanner.nextDouble();

        System.out.println("Producto 5");
        precio5 = scanner.nextDouble();

        resultado = precio1 + precio2 + precio3 + precio4 + precio5;
        System.out.println("Resultado es: " + resultado);

        totalDescuento = resultado * DESCUENTO;
        System.out.println("Total con descuento: " + totalDescuento);

        totalDescuento = resultado - (resultado * DESCUENTO);
        System.out.println("Total con descuento: " + totalDescuento);

    }

}