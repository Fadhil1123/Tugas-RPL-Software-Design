import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Customer> customers = new ArrayList<>();
    static ArrayList<Talent> talents = new ArrayList<>();
    static ArrayList<Service> services = new ArrayList<>();
    static ArrayList<ScheduleSlot> slots = new ArrayList<>();
    static ArrayList<Order> orders = new ArrayList<>();
    static ArrayList<ChatMessage> messages = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Add Customer");
            System.out.println("2. Add Talent");
            System.out.println("3. Add Service");
            System.out.println("4. Add Schedule");
            System.out.println("5. Create Order");
            System.out.println("6. Send Message");
            System.out.println("7. View Orders");
            System.out.println("0. Exit");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addCustomer();
                    break;

                case 2:
                    addTalent();
                    break;

                case 3:
                    addService();
                    break;

                case 4:
                    addSchedule();
                    break;

                case 5:
                    createOrder();
                    break;

                case 6:
                    sendMessage();
                    break;

                case 7:
                    viewOrders();
                    break;

            }

        } while (choice != 0);

    }

    static void addCustomer() {

        System.out.print("Customer ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        customers.add(
                new Customer(id, name, "email", "pass")
        );

    }

    static void addTalent() {

        System.out.print("Talent ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        talents.add(
                new Talent(id, name,
                        "email", "pass",
                        "Skill", "Bio")
        );

    }

    static void addService() {

        System.out.print("Service ID: ");
        int id = sc.nextInt();

        System.out.print("Talent ID: ");
        int tid = sc.nextInt();

        sc.nextLine();

        System.out.print("Title: ");
        String title = sc.nextLine();

        services.add(
                new Service(
                        id, tid,
                        title,
                        100.0,
                        "ONLINE"
                )
        );

    }

    static void addSchedule() {

        System.out.print("Slot ID: ");
        int id = sc.nextInt();

        System.out.print("Talent ID: ");
        int tid = sc.nextInt();

        slots.add(
                new ScheduleSlot(
                        id,
                        tid,
                        "10:00",
                        "11:00"
                )
        );

    }

    static void createOrder() {

        System.out.print("Order ID: ");
        int id = sc.nextInt();

        orders.add(
                new Order(
                        id,
                        1,
                        1,
                        1,
                        1,
                        60,
                        "Cafe A"
                )
        );

    }

    static void sendMessage() {

        System.out.print("Message ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Message Text: ");
        String msg = sc.nextLine();

        messages.add(
                new ChatMessage(
                        id,
                        1,
                        1,
                        msg,
                        "Now"
                )
        );

    }

    static void viewOrders() {

        for (Order o : orders) {
            o.displayOrder();
        }

    }

}