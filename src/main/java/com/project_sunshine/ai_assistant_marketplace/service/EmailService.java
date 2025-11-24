package com.project_sunshine.ai_assistant_marketplace.service;

import com.project_sunshine.ai_assistant_marketplace.data.entity.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmailService {
    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;
    @Value("${spring.mail.username}")
    private String fromEmail;
    @Value("${app.name:AI Assistant Marketplace}")
    private String appName;

    public void sendWelcomeEmail(User user) {
        Map<String, Object> variables = new HashMap<>();
        variables.put("userName", user.getFirstName());
        variables.put("appName", appName);
        variables.put("loginUrl", "http://localhost:3000/login");
        sendEmail(user.getEmail(), "Welcome to " + appName, "welcome-email", variables);
    }

    public void sendPasswordResetEmail(User user, String resetToken) {
        Map<String, Object> variables = new HashMap<>();
        variables.put("userName", user.getFirstName());
        variables.put("resetUrl", "http://localhost:3000/reset-password?token=" + resetToken);
        variables.put("appName", appName);
        variables.put("expiryHours", 24);
        sendEmail(user.getEmail(), "Password Reset Request", "password-reset-email", variables);
    }

    public void sendEmailVerification(User user, String verificationToken) {
        Map<String, Object> variables = new HashMap<>();
        variables.put("userName", user.getFirstName());
        variables.put("verificationUrl", "http://localhost:3000/verify-email?token=" + verificationToken);
        variables.put("appName", appName);
        sendEmail(user.getEmail(), "Verify Your Email Address", "email-verification", variables);
    }

    public void sendPurchaseConfirmation(User user, String assistantName, String purchaseId, String price) {
        Map<String, Object> variables = new HashMap<>();
        variables.put("userName", user.getFirstName());
        variables.put("assistantName", assistantName);
        variables.put("purchaseId", purchaseId);
        variables.put("price", price);
        variables.put("appName", appName);
        variables.put("dashboardUrl", "http://localhost:3000/dashboard");

        sendEmail(user.getEmail(), "Purchase Confirmation - " + assistantName, "purchase-confirmation", variables);
    }
//
    public void sendSaleNotification(User creator, String assistantName, String buyerName, String price) {
        Map<String, Object> variables = new HashMap<>();
        variables.put("creatorName", creator.getFirstName());
        variables.put("assistantName", assistantName);
        variables.put("buyerName", buyerName);
        variables.put("price", price);
        variables.put("appName", appName);
        variables.put("dashboardUrl", "http://localhost:3000/dashboard");

        sendEmail(creator.getEmail(), "New Sale - " + assistantName, "sale-notification", variables);
    }

    public void sendApprovalNotification(User creator, String assistantName, boolean isApproved, String reason) {
        Map<String, Object> variables = new HashMap<>();
        variables.put("creatorName", creator.getFirstName());
        variables.put("assistantName", assistantName);
        variables.put("isApproved", isApproved);
        variables.put("reason", reason);
        variables.put("appName", appName);
        variables.put("dashboardUrl", "http://localhost:3000/dashboard");

        String subject = isApproved ?
                "AI Assistant Approved - " + assistantName :
                "AI Assistant Review - " + assistantName;

        sendEmail(creator.getEmail(), subject, "approval-notification.html", variables);
    }

    public void sendWeeklyDigest(User user, Map<String, Object> digestData) {
        Map<String, Object> variables = new HashMap<>();
        variables.put("userName", user.getFirstName());
        variables.put("appName", appName);
        variables.putAll(digestData);

        sendEmail(user.getEmail(), "Your Weekly Digest - " + appName, "weekly-digest", variables);
    }

    public void sendNotificationEmail(User user, String subject, String message, String actionUrl, String actionText) {
        Map<String, Object> variables = new HashMap<>();
        variables.put("userName", user.getFirstName());
        variables.put("message", message);
        variables.put("actionUrl", actionUrl);
        variables.put("actionText", actionText);
        variables.put("appName", appName);

        sendEmail(user.getEmail(), subject, "notification-email", variables);
    }

    private void sendEmail(String to, String subject, String templateName, Map<String, Object> variables) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setFrom(fromEmail);
            helper.setTo(to);
            helper.setSubject(subject);
            Context context = new Context();
            variables.forEach(context::setVariable);
            String htmlContent = templateEngine.process("emails/" + templateName, context);
            helper.setText(htmlContent, true);
            mailSender.send(message);
            log.info("Email sent successfully to: {}", to);
        } catch (MessagingException e) {
            log.error("Failed to send email to: {}", to, e);
            throw new RuntimeException("Failed to send email", e);
        }
    }

}