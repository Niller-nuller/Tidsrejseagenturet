package model;

public class Booking {
    private int id;
    private int customerId;
    private int timemachineId;
    private int timePeriodId;
    private int guideId;
    private Customer customer;
    private Timemachine timemachine;
    private TimePeriod timePeriod;
    private Guide guide;
    public Booking (int id){
        this.id = id;
        this.customerId = customer.getId();
        this.timemachineId = timemachine.getId();
        this.timePeriodId = timePeriod.getId();
        this.guideId = guide.getId();
    }
}
