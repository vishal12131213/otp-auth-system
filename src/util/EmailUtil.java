package util;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.io.InputStream;

import java.util.Properties;

public class EmailUtil {

    private static String FROM_EMAIL ;
    private static String APP_PASSWORD ;

    static {
        try {
            Properties props = new Properties();
            InputStream input =
                    EmailUtil.class.getClassLoader()
                            .getResourceAsStream("email.properties");
            props.load(input);

            FROM_EMAIL = props.getProperty("mail.from");
            APP_PASSWORD = props.getProperty("mail.password");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void sendOtpEmail(String toEmail, String otp) {

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(FROM_EMAIL, APP_PASSWORD);
                    }
                });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(FROM_EMAIL));
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(toEmail)
            );
            message.setSubject("OTP Verification");
            message.setText("Your OTP is: " + otp + "\nValid for 5 minutes.");

            Transport.send(message);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
