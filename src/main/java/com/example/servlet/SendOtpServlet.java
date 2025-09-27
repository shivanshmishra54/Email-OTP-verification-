package com.example.servlet;
// Standard Java Utilities
import java.io.IOException;
import java.util.Properties;

// *** ALL JAKARTA MAIL IMPORTS ***
import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.PasswordAuthentication; // Fixes 'PasswordAuthentication cannot be resolved'
import jakarta.mail.Session; // Fixes 'Session cannot be resolved'
import jakarta.mail.Transport; // Fixes 'Transport cannot be resolved'
import jakarta.mail.internet.InternetAddress; // Fixes 'InternetAddress cannot be resolved'
import jakarta.mail.internet.MimeMessage;

// Standard Jakarta Servlet Imports
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/SendOtpServlet")
public class SendOtpServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String otp = String.valueOf((int) (Math.random() * 900000) + 100000); // 6-digit OTP

        HttpSession session = request.getSession();
        session.setAttribute("otp", otp);
        session.setAttribute("email", email); // optional, in case you need email later

        // Immediately redirect the user to OTP verification page
        response.sendRedirect("verify.html");

        // Start a new thread to send the email
        new Thread(() -> {
            try {
                final String from = "shivansh54mishra@gmail.com";
                final String password = "ylkgxxkfehevznki";

                Properties props = new Properties();
                props.put("mail.smtp.host", "smtp.gmail.com");
                props.put("mail.smtp.port", "587");
                props.put("mail.smtp.auth", "true");
                props.put("mail.smtp.starttls.enable", "true");
                props.put("mail.smtp.connectiontimeout", "3000"); // Optional timeouts
                props.put("mail.smtp.timeout", "3000");

                Session mailSession = Session.getInstance(props, new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(from, password);
                    }
                });

                Message message = new MimeMessage(mailSession);
                message.setFrom(new InternetAddress(from));
                message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(email));
                message.setSubject("Verify Email");
                message.setText("Your OTP is: " + otp);

                Transport.send(message);

                System.out.println("OTP sent successfully to " + email);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }
}
