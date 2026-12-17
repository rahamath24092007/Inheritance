
class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    void send() {
        System.out.println("To: " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {
        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    // Copy constructor
    EmailNotification(EmailNotification e) {
        super(e.recipient, e.message);
        this.subject = e.subject;
        this.attachment = e.attachment;
    }

    void send() {
        System.out.println("\nEmail Notification");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phone;
    int limit;

    SMSNotification(String recipient, String message,
                    String phone, int limit) {
        super(recipient, message);
        this.phone = phone;
        this.limit = limit;
    }

    // Copy constructor
    SMSNotification(SMSNotification s) {
        super(s.recipient, s.message);
        this.phone = s.phone;
        this.limit = s.limit;
    }

    void send() {
        System.out.println("\nSMS Notification");
        System.out.println("To: " + recipient);
        System.out.println("Phone: " + phone);

        if (message.length() > limit) {
            message = message.substring(0, limit);
        }

        System.out.println("Message: " + message);
    }
}

class PushNotification extends Notification {
    String deviceId;
    String priority;

    PushNotification(String recipient, String message,
                     String deviceId, String priority) {
        super(recipient, message);
        this.deviceId = deviceId;
        this.priority = priority;
    }

    // Copy constructor
    PushNotification(PushNotification p) {
        super(p.recipient, p.message);
        this.deviceId = p.deviceId;
        this.priority = p.priority;
    }

    void send() {
        System.out.println("\nPush Notification");
        super.send();
        System.out.println("Device ID: " + deviceId);
        System.out.println("Priority: " + priority);
    }
}

public class NotificationDemo {
    public static void main(String[] args) {

        EmailNotification e1 = new EmailNotification(
            "Ravi", "Welcome to our service",
            "Welcome Email", true
        );

        SMSNotification s1 = new SMSNotification(
            "Priya", "Your order has been successfully placed",
            "9876543210", 20
        );

        PushNotification p1 = new PushNotification(
            "Arun", "You have a new notification",
            "DEV101", "High"
        );

        // Creating copies
        EmailNotification e2 = new EmailNotification(e1);
        SMSNotification s2 = new SMSNotification(s1);
        PushNotification p2 = new PushNotification(p1);

        e2.send();
        s2.send();
        p2.send();
    }
}

