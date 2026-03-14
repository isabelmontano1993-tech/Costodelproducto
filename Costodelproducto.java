
public class Costodelproducto {
    public static double calcularcosto(double precio, int cantidad) {
        double costo = precio * cantidad;
        return costo;
    }
    public static void main(String[] args) {
 
       double precio = 10.5;
       int cantidad = 3;
       double resultado;
       
       resultado = calcularcosto(precio, cantidad);
               
               System.out.println("El precio del producto es:  " + precio);
                System.out.println("La cantidad del producto es:  " + cantidad);
                System.out.println("El total del producto es:  " + resultado);
                
    }
}

