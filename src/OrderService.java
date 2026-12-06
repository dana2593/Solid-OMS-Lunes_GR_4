public class OrderService {
    private final MemoryOrderRepository repository = new MemoryOrderRepository();
    private final DiscountCalculator discounts;
    private final NotificationService notifications = new EmailNotification();
    private final InvoiceGenerator invoices = new InvoiceGenerator();
    private final SendNotification notification = new SendNotification();
    
    public OrderService(DiscountCalculator discounts) {
        this.discounts = discounts;
    }

    public long processOrder(Order order, Payment payment) {
        long amount = discounts.finalAmount(order);
        long collected;
        if (payment instanceof DeferredPayment) {
            collected = 0; // Current business rule: deferred payment is allowed.
        } else {
            collected = payment.pay(amount);
        }
        repository.save(order);
        System.out.println(
            invoices.generateInvoice(order, amount, collected)
        );
        System.out.println(
            notification.sendNotification(order)
        );      
        return collected;
    }
    public Order findOrder(String id) { return repository.find(id); }
 
}
 