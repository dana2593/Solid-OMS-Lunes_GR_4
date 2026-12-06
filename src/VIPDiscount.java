public class VIPDiscount implements DiscountPolicy {

    @Override
    public int getPercentage() {
        return 20;
    }
}