import Java.util.Scanner;
public class Supercines {

    public static void main (String[] args){

        Scanner sc= new
        Scanner(System.in);
        mostrarTitulo();

        System.out.print("Nombre del cliente:");
    string nombre = sc. nextLine();
System.out.print("Cantidad de entradas:");
int entradas = sc.nextlnt();
System.out.print("Precio de cada entrada:");
double precio = sc.nextDouble();
double subtotal = calcularSubtotal(entradas,precio);
double descuento = calcularDescuento(subtotal,descuento);
double total = subtotal,descuento;
int puntos = calcularPuntos(total);
mostrarTicket(ombre;subtotal,descuento,total,puntos);
sc.close();
  }
  }
}
