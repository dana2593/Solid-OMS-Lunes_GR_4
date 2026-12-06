import java.util.HashMap;
import java.util.Map;

public class DiscountCalculator {

    private final Map<String, DiscountPolicy> policies =
        new HashMap<>();

    public DiscountCalculator() {
        registerPolicy("REGULAR", new RegularDiscount());
        registerPolicy("PREMIUM", new PremiumDiscount());
    }

    public void registerPolicy(
            String customerType, DiscountPolicy policy) {

        policies.put(customerType, policy);
    }

    public long finalAmount(Order order) {

        DiscountPolicy policy = policies.getOrDefault(
            order.getCustomerType(), new NoDiscount()
        );

        int percentage = policy.getPercentage();

        return order.getTotalCents()
            - order.getTotalCents() * percentage / 100;
    }
}