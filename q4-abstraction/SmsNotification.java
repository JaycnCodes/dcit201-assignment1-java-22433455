// Name: Jason Awuku Afari
// Student ID: 22433455
// Question 4: Abstraction

public class SmsNotification extends Notification implements Schedulable{
    private static final double COST_PER_SEGMENT=0.05;
    private static final int SEGMENT_LENGTH=160;

    public SmsNotification(String recipient, String message){
        super(recipient,message);
    }

    @Override
    public String getChannel(){
        return "SMS";
    }

    @Override
    public boolean isValidRecipient(){
        return getRecipient() !=null && getRecipient().matches("0\\d{9}");
    }
    @Override
    public double getCost(){
        int segments = (getMessage().length()+ SEGMENT_LENGTH-1)/SEGMENT_LENGTH;
        return segments*COST_PER_SEGMENT;
    }
    @Override
    public String schedule(String dateTime){
        return getChannel() + " to "+ getRecipient() + " scheduled for " + dateTime;

    }
}