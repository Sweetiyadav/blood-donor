package com.example.donor.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendBloodRequestNotification(String donorEmail, String donorName, 
                                           String requesterName, String bloodGroup, 
                                           String requesterContact) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(donorEmail);
            message.setSubject("Blood Donation Request - " + bloodGroup);
            message.setText(
                "Dear " + donorName + ",\n\n" +
                "You have received a blood donation request.\n\n" +
                "Request Details:\n" +
                "- Requester: " + requesterName + "\n" +
                "- Blood Group Needed: " + bloodGroup + "\n" +
                "- Contact: " + requesterContact + "\n\n" +
                "Please login to your account to respond to this request.\n\n" +
                "Thank you for being a life saver!\n" +
                "Blood Donation Management System"
            );
            
            mailSender.send(message);
        } catch (Exception e) {
            System.out.println("Error sending email: " + e.getMessage());
        }
    }

    public void sendRequestConfirmation(String requesterEmail, String requesterName, 
                                      String donorName, String bloodGroup) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(requesterEmail);
            message.setSubject("Blood Request Sent Successfully");
            message.setText(
                "Dear " + requesterName + ",\n\n" +
                "Your blood donation request has been sent successfully.\n\n" +
                "Request Details:\n" +
                "- Donor: " + donorName + "\n" +
                "- Blood Group: " + bloodGroup + "\n\n" +
                "The donor will be notified and may contact you soon.\n\n" +
                "Thank you for using our service!\n" +
                "Blood Donation Management System"
            );
            
            mailSender.send(message);
        } catch (Exception e) {
            System.out.println("Error sending confirmation email: " + e.getMessage());
        }
    }
    
    // Generic email sending method
    public void sendEmail(String to, String subject, String body) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);
            
            mailSender.send(message);
        } catch (Exception e) {
            System.out.println("Error sending email: " + e.getMessage());
        }
    }
    
    // Send OTP via email
    public void sendOtpEmail(String email, String name, String otp) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(email);
            message.setSubject("Blood Donation System - Email Verification");
            message.setText(
                "Dear " + name + ",\n\n" +
                "Your OTP for email verification is: " + otp + "\n\n" +
                "This OTP is valid for 10 minutes.\n\n" +
                "Thank you for registering with Blood Donation Management System!"
            );
            
            mailSender.send(message);
        } catch (Exception e) {
            System.out.println("Error sending OTP email: " + e.getMessage());
        }
    }
}