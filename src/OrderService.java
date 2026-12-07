public class OrderService {
    private final OrderRepository repository;   
    private final DiscountCalculator discounts;
    private final NotificationService notifications = new EmailNotification();
    private final InvoiceGenerator invoices = new InvoiceGenerator();
    private final SendNotification notification = new SendNotification();
    
    public OrderService(DiscountCalculator discounts, OrderRepository repository) {   
        this.discounts = discounts;
        this.repository = repository;   
    }

    public long processOrder(Order order, Payment payment) {
        long amount = discounts.finalAmount(order);
        long collected = payment.pay(amount);
        repository.save(order);
        System.out.println(invoices.generateInvoice(order, amount, collected));
        notifications.sendEmail(notification.sendNotification(order));
        return collected;
    }

    public Order findOrder(String id) {
        return repository.find(id);
    }

    
}
