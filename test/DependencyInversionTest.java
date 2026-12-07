import java.util.ArrayList;
import java.util.List;

public class DependencyInversionTest {
    private static class ListOrderRepository implements OrderRepository {
        private final List<Order> orders = new ArrayList<>();
        public void save(Order order) { orders.add(order); }
        public Order find(String id) {
            for (Order o : orders) if (o.getId().equals(id)) return o;
            return null;
        }
    }

    public static void main(String[] args) {
        ListOrderRepository repo = new ListOrderRepository();
        OrderService service = new OrderService(new DiscountCalculator(), repo);
        Order order = new Order("D1", 10000, "REGULAR");
        service.processOrder(order, new CreditCardPayment());

        if (repo.find("D1") != order) throw new AssertionError("save");
        if (service.findOrder("D1") != order) throw new AssertionError("find");
        if (service.findOrder("missing") != null) throw new AssertionError("unknown");
        System.out.println("PASS: alternative repository");
    }
}