
public class OpenClosedTest {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }
    public static void main(String[] args) {
        DiscountCalculator calculator = new DiscountCalculator();
        calculator.registerPolicy("VIP", new VIPDiscount());
        Order vip = new Order("T4", 30000, "VIP");
        check("VIP discount", calculator.finalAmount(vip) == 24000);
        OrderService service = new OrderService(calculator, new MemoryOrderRepository());
        check("VIP immediate payment", service.processOrder(vip, new CreditCardPayment()) == 24000);
        check("Stored VIP order", service.findOrder("T4") == vip);
        check("Regular discount after extension", calculator.finalAmount(new Order("T5", 10000, "REGULAR")) == 9500);
        check("Premium discount after extension", calculator.finalAmount(new Order("T6", 20000, "PREMIUM")) == 18000);
        check("Unknown customer after extension", calculator.finalAmount(new Order("T7", 10000, "OTHER")) == 10000);
        calculator.registerPolicy("CORPORATE", () -> 15);
        check("Corporate discount", calculator.finalAmount(new Order("T8", 10000, "CORPORATE")) == 8500);
        System.out.println("Passed: " + passed);
    }
}
