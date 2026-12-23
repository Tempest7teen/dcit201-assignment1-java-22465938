// Name: Alvin Dziedzorm Avevor
// Student ID: 22465938
// Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures resume on Monday."));
        service.add(new SmsNotification("0501234567", "Reminder: DCIT 201 Assignment 1 is due this Friday. Submit the ZIP of your GitHub repository on Sakai before 11:59 PM. Late submissions will not be accepted, so please plan ahead."));
        service.add(new EmailNotification("ama.mensah@st.ug.edu.gh", "Your exam timetable has been published on the student portal."));
        service.add(new EmailNotification("kofi.gmail", "This email has an invalid address."));
        service.add(new PushNotification("tok_abc123xyz", "New grade posted for DCIT 201."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        service.scheduleAll("2027-01-10 08:00");
    }
}