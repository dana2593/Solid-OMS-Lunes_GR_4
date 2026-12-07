public class Main {
    public static void main(String[] args) {
        DiscountCalculator calculator =
            new DiscountCalculator();
        calculator.registerPolicy(
            "VIP", new VIPDiscount()
        );
        OrderService service =
            new OrderService(calculator, new MemoryOrderRepository());
        service.processOrder(
            new Order("A01", 10000, "REGULAR"),
            new CreditCardPayment()
        );
        service.processOrder(
            new Order("A02", 20000, "PREMIUM"),
            new DeferredPayment()
        );
        service.processOrder(
            new Order("A03", 30000, "VIP"),
            new CreditCardPayment()
        );
        
    }
}