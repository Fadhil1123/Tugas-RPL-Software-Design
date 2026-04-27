public class ScheduleSlot {

    private int slotId;
    private int talentId;
    private String startTime;
    private String endTime;
    private boolean isAvailable;

    public ScheduleSlot(int slotId, int talentId,
                        String startTime, String endTime) {

        this.slotId = slotId;
        this.talentId = talentId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.isAvailable = true;
    }

    public int getSlotId() {
        return slotId;
    }

    public void markBooked() {
        isAvailable = false;
    }

    public void markAvailable() {
        isAvailable = true;
    }

    public void displaySlot() {
        System.out.println(slotId +
                " | " + startTime +
                " - " + endTime +
                " | Available: " + isAvailable);
    }

}