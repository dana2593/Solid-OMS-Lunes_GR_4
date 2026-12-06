public class DeferredPayment implements Payment {
    // Pago diferido: el pedido se acepta, pero hoy no se cobra nada.
    @Override
    public long pay(long amountCents) { return 0; }
}
