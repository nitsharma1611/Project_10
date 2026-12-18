package com.rays.email;

import java.util.HashMap;
import java.time.Year;
import java.net.URI;

import org.springframework.web.util.HtmlUtils;

public class EmailBuilder {

    // User Registration Email
    public static String getUserRegistrationMessage(
            HashMap<String, String> map) {

        String content = """
            <p>Dear <b>%s</b>,</p>

            <p>Welcome to the Online Result System (ORS).</p>

            <p>Your account has been successfully created.
            We are delighted to have you on board.</p>

            <div style="background-color:#f1f5f9;
                        padding:18px;border-radius:6px;">

                <b>Account Details</b>

                <p>Login ID: <b>%s</b></p>

                <p>Account Status:
                    <b style="color:green;">Active</b>
                </p>

            </div>

            <p>You can now sign in to your account
            and access the available services.</p>

            <p>Thank you for choosing ORS.</p>
            """.formatted(
                getFullName(map),
                escape(map.get("login"))
            );

        return getEmailTemplate(
                "Welcome to ORS!",
                "Registration Successful",
                content);
    }


 // Forgot Password Email
    public static String getForgetPasswordMessage(
            HashMap<String, String> map) {

        String content = """
            <p>Dear <b>%s</b>,</p>

            <p>We received a password recovery request
            for your ORS account.</p>

            <div style="background-color:#f1f5f9;
                        padding:18px;border-radius:6px;">

                <b>Account Credentials</b>

                <p>Login ID: <b>%s</b></p>

                <p>Password: <b>%s</b></p>

            </div>

            <p>You can now sign in to your ORS account
            using the above credentials.</p>

            <p>For security reasons, we recommend
            changing your password after login.</p>

            <p>If you did not request password recovery,
            please contact our support team.</p>

            """.formatted(
                getFullName(map),
                escape(map.get("login")),
                escape(map.get("password"))
            );

        return getEmailTemplate(
                "Password Recovery",
                "Account Security Notification",
                content);
    }

    // Change Password Email
    public static String getChangePasswordMessage(
            HashMap<String, String> map) {

        String content = """
            <p>Dear <b>%s</b>,</p>

            <p>This email confirms that your ORS account
            password has been successfully updated.</p>

            <div style="background-color:#f1f5f9;
                        padding:18px;border-radius:6px;">

                <p>Login ID: <b>%s</b></p>

                <p>Password Status:
                    <b style="color:green;">
                        Updated Successfully
                    </b>
                </p>

            </div>

            <p>You can now sign in using your
            new password.</p>

            <p style="color:#b91c1c;">

                <b>Security Alert:</b>

                If you did not make this change,
                please contact our support team immediately.

            </p>
            """.formatted(
                getFullName(map),
                escape(map.get("login"))
            );

        return getEmailTemplate(
                "Password Changed Successfully",
                "Account Security Notification",
                content);
    }


    // Common Email Template
    private static String getEmailTemplate(
            String title, String subtitle, String content) {

        return """
            <!DOCTYPE html>
            <html>
            <head>
                <meta charset="UTF-8">
                <meta name="viewport"
                      content="width=device-width, initial-scale=1.0">
            </head>

            <body style="margin:0;padding:20px;
                         background-color:#f1f5f9;
                         font-family:Arial,sans-serif;
                         color:#334155;">

                <table width="100%%" cellpadding="0"
                       cellspacing="0">

                    <tr>
                        <td align="center">

                            <table width="100%%" cellpadding="0"
                                   cellspacing="0"
                                   style="max-width:600px;
                                          background-color:#ffffff;
                                          border-radius:8px;">

                                <!-- Header -->

                                <tr>
                                    <td style="background-color:#142c50;
                                               padding:25px;
                                               text-align:center;
                                               color:white;">

                                        <h2 style="margin:0;">
                                            RAYS TECHNOLOGIES
                                        </h2>

                                        <p style="margin-bottom:0;">
                                            Online Result System (ORS)
                                        </p>

                                    </td>
                                </tr>

                                <!-- Body -->

                                <tr>
                                    <td style="padding:30px;
                                               font-size:15px;
                                               line-height:1.7;">

                                        <h2 style="color:#142c50;
                                                   text-align:center;">
                                            %s
                                        </h2>

                                        <p style="color:#15803d;
                                                  text-align:center;">
                                            <b>%s</b>
                                        </p>

                                        %s

                                        <p>Best regards,<br>
                                            <b>Team ORS</b><br>
                                            Rays Technologies
                                        </p>

                                        <hr style="border:0;
                                                   border-top:1px solid #ddd;">

                                        <p style="font-size:13px;">
                                            <b>Need Assistance?</b><br>

                                            Email:
                                            <a href="mailto:hrd@sunrays.co.in">
                                                hrd@sunrays.co.in
                                            </a><br>

                                            Phone: +91 98273 60504
                                        </p>

                                    </td>
                                </tr>

                                <!-- Footer -->

                                <tr>
                                    <td style="background-color:#e2e8f0;
                                               padding:20px;
                                               text-align:center;
                                               font-size:12px;
                                               color:#64748b;">

                                        <p>
                                            &copy; %d Rays Technologies.
                                            All Rights Reserved.
                                        </p>

                                        <p>This is an automated email.
                                           Please do not reply.</p>

                                    </td>
                                </tr>

                            </table>

                        </td>
                    </tr>

                </table>

            </body>
            </html>
            """.formatted(
                title,
                subtitle,
                content,
                Year.now().getValue()
            );
    }


    // Get User Full Name
    private static String getFullName(
            HashMap<String, String> map) {

        return (escape(map.get("firstName")) + " "
                + escape(map.get("lastName"))).trim();
    }


    // Prevent HTML Injection
    private static String escape(String value) {

        return HtmlUtils.htmlEscape(
                value == null ? "" : value);
    }
}