package messagingbridge;

interface MessageSender {
    void sendMessage(String content);
}

class EmailSender implements MessageSender {
    public void sendMessage(String content) {
        System.out.println("Email sent: " + content);
    }
}

class WhatsAppSender implements MessageSender {
    public void sendMessage(String content) {
        System.out.println("WhatsApp message sent: " + content);
    }
}

class SMSSender implements MessageSender {
    public void sendMessage(String content) {
        System.out.println("SMS sent: " + content);
    }
}

abstract class Message {
    protected MessageSender sender;

    public Message(MessageSender sender) {
        this.sender = sender;
    }

    public abstract void send(String content);
}

class TextMessage extends Message {
    public TextMessage(MessageSender sender) {
        super(sender);
    }

    public void send(String content) {
        sender.sendMessage("[Text] " + content);
    }
}

class ImageMessage extends Message {
    public ImageMessage(MessageSender sender) {
        super(sender);
    }

    public void send(String content) {
        sender.sendMessage("[Image] " + content);
    }
}

class AudioMessage extends Message {
    public AudioMessage(MessageSender sender) {
        super(sender);
    }

    public void send(String content) {
        sender.sendMessage("[Audio] " + content);
    }
}

public class MessagingSystem {
    public static void main(String[] args) {
        MessageSender sms = new SMSSender();
        MessageSender email = new EmailSender();
        MessageSender whatsapp = new WhatsAppSender();

        Message textSMS = new TextMessage(sms);
        Message imageEmail = new ImageMessage(email);
        Message audioWhatsApp = new AudioMessage(whatsapp);

        textSMS.send("Your ComBank OTP is 456777");
        imageEmail.send("invoice_receipt.png");
        audioWhatsApp.send("meeting4_voice_note.m4a");
    }
}
