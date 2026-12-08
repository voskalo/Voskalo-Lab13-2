package ua.edu.ucu.apps.orders.mail;

/** A letter about a gift: chocolates for clients under 18, wine for adults. */
public class GiftMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String gift = client.getAge() < ADULT_AGE ? "a box of chocolates" : "a bottle of wine";
        String body = MailTemplate.greeting(client) + "\n\n"
                + "Thank you for being with us! We have prepared " + gift + " for you.\n"
                + "Pick it up with your next order.\n\n"
                + "Your Flower Store";
        return new Mail(client.getEmail(), "A gift for you", body);
    }
}
