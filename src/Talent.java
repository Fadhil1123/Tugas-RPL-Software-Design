public class Talent extends User implements MessageSender {

    private String skills;
    private String bio;

    public Talent(int userId, String name, String email, String password,
                  String skills, String bio) {

        super(userId, name, email, password, "Talent");

        this.skills = skills;
        this.bio = bio;
    }

    public void addService() {
        System.out.println("Adding service...");
    }

    public void addSchedule() {
        System.out.println("Adding schedule...");
    }

    public void viewOrders() {
        System.out.println("Viewing orders...");
    }

    @Override
    public void sendMessage() {
        System.out.println("Talent sending message...");
    }

    @Override
    public void showMenu() {
        System.out.println("Talent Menu");
    }

}