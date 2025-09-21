public class CalculoDescuento {

    // Método que calcula el descuento recibiendo monto y porcentaje
    public static double calcularDescuento(double montoTotal, double porcentajeDescuento) {
        return montoTotal * (porcentajeDescuento / 100);
    }

    // Sobrecarga del método: solo recibe el monto, aplica 10% por defecto
    public static double calcularDescuento(double montoTotal) {
        return montoTotal * 0.10; // 10% de descuento
    }

    public static void main(String[] args) {
        double monto1 = 20.0;
        double monto2 = 30.0;

        // Llamada usando solo el monto (usa 10%)
        double descuento1 = calcularDescuento(monto1);
        double totalPagar1 = monto1 - descuento1;

        // Llamada usando monto y porcentaje (ej: 15%)
        double descuento2 = calcularDescuento(monto2, 15);
        double totalPagar2 = monto2 - descuento2;

        // Mostrar resultados
        System.out.println("Compra 1:");
        System.out.println("Monto original: $" + monto1);
        System.out.println("Descuento aplicado: $" + descuento1);
        System.out.println("Monto final a pagar: $" + totalPagar1);

        System.out.println("\nCompra 2:");
        System.out.println("Monto original: $" + monto2);
        System.out.println("Descuento aplicado: $" + descuento2);
        System.out.println("Monto final a pagar: $" + totalPagar2);
    }
}