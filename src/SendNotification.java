public class SendNotification {
 
    public String sendNotification(Order order) {
        return "Order confirmed: " + order.getId();
    }
}
 