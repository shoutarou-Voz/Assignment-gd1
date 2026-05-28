package com.oe.util;

import javax.mail.*;
import javax.mail.internet.*;
import java.io.UnsupportedEncodingException;
import java.util.Properties;

/**
 * Tiện ích gửi email (JavaMail API)
 * Dùng cho:
 *  - Gửi email chào mừng sau đăng ký
 *  - Gửi lại mật khẩu khi quên
 *  - Chia sẻ link video cho bạn bè
 */
public class EmailUtil {

    // ---- Thay bằng tài khoản Gmail của bạn ----
    private static final String FROM_EMAIL    = "noreply.oe.entertainment@gmail.com";
    private static final String FROM_PASSWORD = "your_app_password"; // Google App Password
    private static final String FROM_NAME     = "Online Entertainment";
    // -------------------------------------------

    private static Session buildSession() {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        return Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(FROM_EMAIL, FROM_PASSWORD);
            }
        });
    }

    /**
     * Gửi một email HTML đến địa chỉ toEmail
     */
    public static void sendEmail(String toEmail, String subject, String htmlBody)
            throws MessagingException {
        try {
            Session session = buildSession();
            Message message = new MimeMessage(session);

            message.setFrom(new InternetAddress(FROM_EMAIL, FROM_NAME, "UTF-8"));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject(subject);
            message.setContent(htmlBody, "text/html; charset=UTF-8");

            Transport.send(message);
        } catch (UnsupportedEncodingException e) {
            throw new MessagingException("Lỗi mã hóa tên email hoặc tiêu đề email", e);
        }
    }

    /** Email chào mừng sau khi đăng ký */
    public static void sendWelcomeEmail(String toEmail, String fullname) {
        String subject = "Chào mừng bạn đến với Online Entertainment!";
        String body = "<h2>Xin chào, " + fullname + "!</h2>"
                    + "<p>Cảm ơn bạn đã đăng ký tài khoản tại <strong>Online Entertainment</strong>.</p>"
                    + "<p>Giờ đây bạn có thể:</p>"
                    + "<ul><li>Xem và thích các tiểu phẩm hài</li>"
                    + "<li>Chia sẻ video cho bạn bè</li>"
                    + "<li>Lưu danh sách yêu thích của riêng bạn</li></ul>"
                    + "<p>Chúc bạn có những giây phút giải trí vui vẻ!</p>"
                    + "<br><p><em>— Đội ngũ Online Entertainment</em></p>";
        try {
            sendEmail(toEmail, subject, body);
        } catch (Exception e) {
            System.err.println("Gửi email chào mừng thất bại: " + e.getMessage());
        }
    }

    /** Email gửi lại mật khẩu khi quên */
    public static void sendForgotPasswordEmail(String toEmail, String fullname, String password) {
        String subject = "Online Entertainment - Lấy lại mật khẩu";
        String body = "<h2>Xin chào, " + fullname + "!</h2>"
                    + "<p>Chúng tôi nhận được yêu cầu lấy lại mật khẩu từ bạn.</p>"
                    + "<p>Mật khẩu hiện tại của bạn là: <strong>" + password + "</strong></p>"
                    + "<p>Vui lòng đăng nhập và đổi mật khẩu ngay để bảo mật tài khoản.</p>"
                    + "<br><p><em>— Đội ngũ Online Entertainment</em></p>";
        try {
            sendEmail(toEmail, subject, body);
        } catch (Exception e) {
            System.err.println("Gửi email mật khẩu thất bại: " + e.getMessage());
        }
    }

    /** Email chia sẻ link video cho bạn bè */
    public static void sendShareEmail(String toEmail, String senderName,
                                      String videoTitle, String videoLink) {
        String subject = senderName + " chia sẻ một tiểu phẩm hài với bạn!";
        String body = "<h2>Xin chào!</h2>"
                    + "<p><strong>" + senderName + "</strong> muốn chia sẻ tiểu phẩm hài này với bạn:</p>"
                    + "<h3>" + videoTitle + "</h3>"
                    + "<p><a href='" + videoLink + "' style='background:#f60;color:#fff;"
                    + "padding:10px 20px;text-decoration:none;border-radius:5px;'>"
                    + "▶ Xem ngay</a></p>"
                    + "<br><p><em>— Online Entertainment</em></p>";
        try {
            sendEmail(toEmail, subject, body);
        } catch (Exception e) {
            System.err.println("Gửi email share thất bại (" + toEmail + "): " + e.getMessage());
        }
    }
}