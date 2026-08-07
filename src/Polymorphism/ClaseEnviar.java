package Polymorphism;

public class ClaseEnviar {
    public static void main(String[] args) {

        // 6. Crea una clase Notification con método send(), y subclases EmailNotification, SMSNotification.
        //  Luego crea una función sendNotification(Notification n) que reciba cualquier tipo y lo ejecute.
        EmailNotification email = new EmailNotification();
        SMSNotification sms = new SMSNotification();

        sendNotification(email);
        sendNotification(sms);

    }

    public static class Notification {
        public void send() {
            System.out.println("Sending notification...");
        }
    }
    public static void sendNotification(Notification x) {
        x.send();
    }

    public static class EmailNotification extends Notification {
        public void send() {
            System.out.println("Sending Email notification...");
        }


    }
    public static class SMSNotification extends Notification {
        public void send() {
            System.out.println("Sending SMS notification...");
        }
    }
}
