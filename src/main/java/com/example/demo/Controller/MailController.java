package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@RestController
public class MailController {

    @Autowired
    private JavaMailSender mailSender;

    @GetMapping("/sendmail")
    public String sendMail() {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

            helper.setTo("khushiwalmiki12@gmail.com");
            helper.setFrom("khushiwalmiki12@gmail.com");
            helper.setSubject("🌸 Greetings from Spring Boot Mail Service");

            // ✨ Attractive HTML Email Template
            String htmlBody = """
                    <html>
                    <head>
                        <style>
                            @keyframes fadeIn {
                                from { opacity: 0; transform: translateY(10px); }
                                to { opacity: 1; transform: translateY(0); }
                            }
                            body {
                                font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                                background-color: #f6f8fb;
                                margin: 0;
                                padding: 0;
                            }
                            .container {
                                max-width: 650px;
                                margin: 40px auto;
                                background: #ffffff;
                                border-radius: 15px;
                                box-shadow: 0 4px 20px rgba(0,0,0,0.1);
                                overflow: hidden;
                                animation: fadeIn 1s ease-in-out;
                            }
                            .header {
                                background: linear-gradient(135deg, #4CAF50, #81C784);
                                color: white;
                                text-align: center;
                                padding: 30px 20px;
                            }
                            .header h1 {
                                margin: 0;
                                font-size: 26px;
                                letter-spacing: 1px;
                            }
                            .content {
                                padding: 25px 30px;
                                color: #333;
                                line-height: 1.6;
                            }
                            .content h2 {
                                color: #4CAF50;
                            }
                            .summary {
                                background-color: #f1fdf5;
                                border-left: 5px solid #4CAF50;
                                padding: 15px;
                                margin: 20px 0;
                                border-radius: 8px;
                            }
                            .footer {
                                text-align: center;
                                background-color: #f9f9f9;
                                padding: 15px;
                                font-size: 14px;
                                color: #777;
                                border-top: 1px solid #eee;
                            }
                            .signature {
                                text-align: right;
                                margin-top: 30px;
                                font-style: italic;
                            }
                            .btn {
                                display: inline-block;
                                background: #4CAF50;
                                color: white;
                                padding: 10px 20px;
                                border-radius: 25px;
                                text-decoration: none;
                                transition: background 0.3s;
                            }
                            .btn:hover {
                                background: #43a047;
                            }
                        </style>
                    </head>
                    <body>
                        <div class="container">
                            <div class="header">
                                <h1>🌸 Spring Boot Mail Service</h1>
                            </div>

                            <div class="content">
                                <h2>Hello Khushi 👋,</h2>
                                <p>
                                    I hope you’re doing great today! This is a <b>beautifully designed HTML email</b> sent using 
                                    <span style="color: #4CAF50;">Spring Boot’s JavaMailSender</span>.
                                </p>
                                
                                <div class="summary">
                                    <b>📬 Quick Summary:</b>
                                    <ul>
                                        <li>Framework: <b>Spring Boot</b></li>
                                        <li>Mail Type: <b>HTML Template</b></li>
                                        <li>Status: <b>Delivered Successfully ✅</b></li>
                                    </ul>
                                </div>

                                <p>
                                    You can style your emails with gradients, cards, and even buttons!<br>
                                    Try adding your own logo or brand colors for a personal touch.
                                </p>

                                <a href="https://spring.io/projects/spring-boot" class="btn">Learn More</a>

                                <div class="signature">
                                    <p>Warm Regards,<br>
                                    <b>Khushi Walmiki</b><br>
                                    <i>Spring Boot Developer</i></p>
                                </div>
                            </div>

                            <div class="footer">
                                © 2025 Spring Boot Mail Service | Designed by Khushi 🌸
                            </div>
                        </div>
                    </body>
                    </html>
                    """;

            helper.setText(htmlBody, true); // enable HTML format

            mailSender.send(mimeMessage);

            return "✅ Beautiful HTML email sent successfully to khushiwalmiki12@gmail.com!";
        } catch (MessagingException e) {
            e.printStackTrace();
            return "❌ Error while sending email: " + e.getMessage();
        }
    }
}
