// Name: Jason Awuku Afari
// Student ID: 22433455
// Question 4: Abstraction

public class NotificationTest{
    public static void main(String[] args){
        NotificationService service = new NotificationService();

        String longMessage= "Exam timetable update. ".repeat(9);

        service.add(new SmsNotification("0234580992", "Lectures resume on Monday. "));
        service.add(new SmsNotification("0546234560", longMessage));
        service.add(new SmsNotification("12345", "Test message"));
        service.add(new EmailNotification("student@ug.edu.gh", "Fee reminder"));
        service.add(new EmailNotification("student-at-ug-edu.gh", "Your results are ready"));
        service.add(new PushNotification("tok_abc123jhx706","New notice on the portal."));

        System.out.println("Sending all");
        double total = service.sendAll();
        System.out.println(String.format("Total cost: GHS %.2f", total));

        System.out.println();
        System.out.println("Scheduling for 2026-12-20 09:00");
        service.scheduleAll("2026-12-20 09:00");
    }
}