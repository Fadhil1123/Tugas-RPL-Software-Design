public class Customer extends User implements MessageSender {

    public Customer(int userId, String name, String email, String password) {
        super(userId, name, email, password, "Customer");
    }

    public void viewServices() {
        System.out.println("Viewing services...");
    }

    public void createOrder() {
        System.out.println("Creating order...");
    }

    public void viewOrders() {
        System.out.println("Viewing orders...");
    }

    @Override
    public void sendMessage() {
        System.out.println("Customer sending message...");
    }

    @Override
    public void showMenu() {
        System.out.println("Customer Menu");
    }

}