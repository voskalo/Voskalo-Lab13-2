package ua.edu.ucu.apps.orders.mail;

/** A birthday greeting from the shop. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client) + "\n\n"
                + "Happy birthday! The whole flower shop wishes you a wonderful year full of joy.\n"
                + "Come by for a bouquet: today it is 20% off for you.\n\n"
                + "Your Flower Store";
        return new Mail(client.getEmail(), "Happy birthday, " + client.getName() + "!", body);
    }
}
