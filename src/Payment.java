/**
 * Contrato común para todas las modalidades de pago (LSP).
 *
 * Precondición: amountCents > 0.
 * Postcondición: devuelve el monto cobrado inmediatamente, en centavos,
 * siempre dentro del rango 0 <= cobrado <= amountCents.
 *
 * Cualquier implementación puede sustituir a otra sin que el cliente
 * (OrderService) necesite conocer el tipo concreto.
 */
public interface Payment {
    long pay(long amountCents);
}
