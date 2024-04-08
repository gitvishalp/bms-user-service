package com.bms.util;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.Base64;

import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Component
public class CodeMailSender implements Serializable {
	
	
	private static final long serialVersionUID = -3352576607392595839L;
	
	private final JavaMailSender mailSender;
	
	
	public String sendResetPasswordLink(String name, String senderEmail, String code) throws UnsupportedEncodingException, MessagingException {
		try {
			MimeMessage message = mailSender.createMimeMessage();           
		    MimeMessageHelper helper = new MimeMessageHelper(message);
		    helper.setFrom("noreply@BMS");
		    helper.setTo(senderEmail);
	        Base64.Encoder encoder = Base64.getEncoder();
	        String encodeEmail = encoder.encodeToString(senderEmail.getBytes());
	        String encodeCode = encoder.encodeToString(code.getBytes());
		    String subject = "BMS- ForgetPassword";
		     
		    String content = "<div class='header' style='background-color:#0593BC;color:#fff;width:100%;height:40px;text-align:center;'><h1>RESET PASSWORD<h1></div>"+
		    		"<p>Dear "+name+","+ "</p>"
		            + "<p> We received a request to reset the password for your BMS portal"
		            + " associated with BMS. Your security is our top priority,"
		            + " and we are here to assist you in accessing your account securely."
		            + "<br>Follow this link to reset your password:</p>"
		            + "<a href='http://localhost:4200/reset-password-Link?e="+encodeEmail+"&c="+encodeCode+"'>https://bms-portal/reset-password?e="+encodeEmail+encodeCode+"</a>"
		            + "<br>"
		            + "<b>Team BMS<b><br>"
		            + "<h2 style='color:#0593BC'>BMS</h2>";
		    helper.setSubject(subject);
		    helper.setText(content, true);
		    mailSender.send(message); 
			return "Code send to registered Email!! ";
		}catch(Exception ex) {
			return ex.toString();
		}
		
	}
	
	public String userCreation(String name, String senderEmail) throws UnsupportedEncodingException, MessagingException {
		try {
			MimeMessage message = mailSender.createMimeMessage();           
		    MimeMessageHelper helper = new MimeMessageHelper(message);
		    helper.setFrom("noreply@BMS");
		    helper.setTo(senderEmail);
		    String subject = "Welcome to BMS Online Banking!";
		    String content = 
		    		"<div class='header' style='background-color:#0593BC;color:#fff;width:100%;height:40px;text-align:center;'><h1>WELCOME TO BMS<h1></div>"+
		    		"<p>Dear "+name+","+ "</p>"
		            + "<p>Welcome to BMS Online Banking!"
		            + " We are thrilled to have you join our community of valued customers."
		            + " With our online banking services, managing your finances has never been easier.<p><br>"
		            + "Here are a few things you can do to get started!:<br>"
		            + "<table style='text-align:left';width:100%; border:1px solid black;>"
		            +  "<tr><th>1. Update Address:</th><td>After signup first of all you need to update your address. to do this go to 'My Portal' then update address.</td></tr>"
		            +  "<tr><th>2. Open Account:</th><td>Go to 'accounts' section and click 'open account'. </td></tr>"
		            +  "<tr><th>3. Upload Documents:</th><td>After opening of account you have to upload necessary documents. </td></tr>"
		            +  "<tr><th>4. Account Activation:</th><td>After verification of your documents and details, your account will be automatically activated. </td></tr>"
		            +  "<tr><th>5. Service Activation:</th><td>After your account get activated you have to enable transaction services manually for it. </td></tr>"
		            +  "<tr><td colspan='2'>to enable services follow these steps:</td></tr>"
		            +  "<tr><td style='text-align:right;'>Step-1:</td><td>click 'accounts' on navigation bar or from side bar. </td></tr>"
		            +  "<tr><td style='text-align:right;'>Step-2:</td><td>click 'services' button of your account on which you want to enable services. </td></tr>"
		            +  "<tr><td style='text-align:right;'>Step-3:</td><td>you will see services screen from there you can enable and disable services. </td></tr>"
		            +  "<tr><th>6. View Account Balances:</th><td>Check your account balances anytime from 'accounts' section.</td></tr>"
		            +  "<tr><th>7. Transfer Funds:</th><td>Easily transfer money between your accounts or to other beneficiaries. </td></tr>"
		            +  "<tr><th>8. Card Transactions:</th><td>You can apply for card and enjoy seamless transaction experience. </td></tr>"
		            +  "<tr><th>9. Mobile Banking:</th><td>Download our mobile app for on-the-go banking access. </td></tr>"
		            +  "</table>"
		            + "Need Help? If you have any questions or need assistance, feel free to contact our customer support team from 'support' section<br>"
		            + "We're here to help you make the most of your banking experience. Thank you for choosing BMS for your financial needs.<br>"
		            + "<b>Team BMS<b><br>"
		            + "<h2 style='color:#0593BC'>BMS</h2>"
		            + "<div class='header' style='background-color:#0593BC;color:#fff;width:100%;height:40px;text-align:center;'><h3>THANK YOU<h3></div>";
;
		    helper.setSubject(subject);
		    helper.setText(content, true);
		    mailSender.send(message); 
			return "success";
		}catch(Exception ex) {
			return ex.toString();
		}
		
	}

}
