public class CreditCardPayment implements Payment {
    // Pago inmediato: cobra el total en el momento.
    @Override
    public long pay(long amountCents) { return amountCents; }
}
