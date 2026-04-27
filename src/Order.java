public class Order {

    private int orderId;
    private int customerId;
    private int talentId;
    private int serviceId;
    private int slotId;
    private int duration;
    private String status;
    private String meetingLocation;

    public Order(int orderId, int customerId,
                 int talentId, int serviceId,
                 int slotId, int duration,
                 String meetingLocation) {

        this.orderId = orderId;
        this.customerId = customerId;
        this.talentId = talentId;
        this.serviceId = serviceId;
        this.slotId = slotId;
        this.duration = duration;
        this.meetingLocation = meetingLocation;
        this.status = "CREATED";
    }

    public int getOrderId() {
        return orderId;
    }

    public void updateStatus(String status) {
        this.status = status;
    }

    public void calculateTotal() {
        System.out.println("Calculating total...");
    }

    public void displayOrder() {
        System.out.println("Order ID: " + orderId +
                " | Status: " + status +
                " | Location: " + meetingLocation);
    }

}