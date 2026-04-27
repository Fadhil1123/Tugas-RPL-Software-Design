public class ChatMessage {

    private int messageId;
    private int orderId;
    private int senderId;
    private String messageText;
    private String timestamp;

    public ChatMessage(int messageId, int orderId,
                       int senderId,
                       String messageText,
                       String timestamp) {

        this.messageId = messageId;
        this.orderId = orderId;
        this.senderId = senderId;
        this.messageText = messageText;
        this.timestamp = timestamp;
    }

    public void displayMessages() {

        System.out.println(
                "[" + timestamp + "] "
                        + senderId + ": "
                        + messageText
        );

    }

}