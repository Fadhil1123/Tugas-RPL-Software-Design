public class Service {

    private int serviceId;
    private int talentId;
    private String title;
    private double price;
    private String serviceType;

    public Service(int serviceId, int talentId,
                   String title, double price, String serviceType) {

        this.serviceId = serviceId;
        this.talentId = talentId;
        this.title = title;
        this.price = price;
        this.serviceType = serviceType;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void displayService() {
        System.out.println(serviceId + " - " + title +
                " | Price: " + price +
                " | Type: " + serviceType);
    }

}