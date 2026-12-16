// Name: Jason Awuku Afari
// Student ID: 22433455
// Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String address = getRecipient();
        if (address == null) {
            return false;
        }
        int at = address.indexOf('@');
        return at > 0 && address.indexOf('.', at) != -1;
    }
    @Override
    public double getCost(){
    return 0.0;
    }
    @Override
    public String schedule (String dateTime){
        return getChannel() + " to " + getRecipient() + " scheduled for " + dateTime;
    }
}
