public class LiskovSubstitutionTest {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }
    // Verifica el contrato de Payment para cualquier implementación.
    private static boolean honoursContract(Payment payment, long amount) {
        long collected = payment.pay(amount);
        return collected >= 0 && collected <= amount;
    }
    public static void main(String[] args) {
        Payment[] payments = { new CreditCardPayment(), new DeferredPayment() };
        for (Payment p : payments) {
            String type = p.getClass().getSimpleName();
            check(type + " honours contract (9500)", honoursContract(p, 9500));
            check(type + " honours contract (1)", honoursContract(p, 1));
        }
        check("Immediate payment collects full amount", new CreditCardPayment().pay(9500) == 9500);
        check("Deferred payment collects nothing now", new DeferredPayment().pay(18000) == 0);

        OrderService service = new OrderService(new DiscountCalculator(), new MemoryOrderRepository());
        check("Service with immediate payment", service.processOrder(new Order("L1", 10000, "REGULAR"), new CreditCardPayment()) == 9500);
        check("Service with deferred payment", service.processOrder(new Order("L2", 20000, "PREMIUM"), new DeferredPayment()) == 0);

        // Una nueva modalidad se integra sin modificar OrderService (sin instanceof).
        Payment halfNow = amount -> amount / 2;
        check("New payment type honours contract", honoursContract(halfNow, 10000));
        check("Service with new payment type", service.processOrder(new Order("L3", 10000, "OTHER"), halfNow) == 5000);
        System.out.println("Passed: " + passed);
    }
}
