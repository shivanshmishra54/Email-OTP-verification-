# 📧 Email OTP Verification System

[![Java](https://img.shields.io/badge/Language-Java-blue?style=for-the-badge&logo=java)](https://www.java.com/)
[![Technology](https://img.shields.io/badge/Tech-Servlets%20|%20JSP-orange?style=for-the-badge)](https://jakarta.ee/specifications/servlet/)
[![Email API](https://img.shields.io/badge/Email%20API-Jakarta%20Mail-red?style=for-the-badge)](https://jakarta.ee/specifications/mail/)
[![License](https://img.shields.io/badge/License-MIT-green.svg?style=for-the-badge)](LICENSE)

---

## 💡 Overview

This project implements a secure, standalone **Email One-Time Password (OTP) verification system** using Java Servlets and the Jakarta Mail API. It demonstrates a fundamental security practice used in user registration, password reset, and sensitive transaction confirmation.

The system manages the entire workflow: generating a random OTP, sending it to the user's email address, storing it in the user session, and verifying the user's input before granting access to a protected resource (`success.html`).

---

## ✨ Key Features

* **OTP Generation:** Generates a secure, randomized numeric OTP.
* **Email Integration:** Uses the **Jakarta Mail API** (formerly JavaMail) to reliably send the OTP via a configured email server (e.g., Gmail).
* **Session Management:** Stores the generated OTP and its expiry time securely within the HTTP Session for validation.
* **Verification Workflow:** Implements a clear multi-step process:
    1.  User enters email (`index.html`).
    2.  OTP is sent and the user is redirected to the verification page (`verify.html`).
    3.  OTP is validated by the `VerifyOtpServlet`.
* **Clear Feedback:** Provides dedicated success (`success.html`) and error (`error.html`) pages.

---

## 🛠 Technology Stack

| Component | Technology | Role |
| :--- | :--- | :--- |
| **Backend** | Java Servlets (Jakarta EE) | Handles core logic (OTP generation, sending, verification). |
| **Email Service** | Jakarta Mail API (`jakarta.mail-api`) | Protocol for sending email (SMTP/SMTPS). |
| **Frontend** | HTML | User interface for input and verification. |
| **Container** | Apache Tomcat / Servlet Container | Execution environment for Servlets and pages. |

---

## ⚙️ Project Setup & Configuration

To get this project running locally, you must configure your email server details.

### Prerequisites

* **Java Development Kit (JDK) 8+**
* **Apache Tomcat** (or any Servlet 6.0 compatible container)
* An Email Account (e.g., Gmail) configured for application access.

### Email Configuration

You must update the hardcoded email credentials within the `SendOtpServlet.java` file.

1.  Open **`src/main/java/com/example/servlet/SendOtpServlet.java`**.

2.  Update the following constants with your **Email Address** and a generated **App Password** (or equivalent for your mail provider):

    ```java
    // ... inside SendOtpServlet.java
    private static final String SENDER_EMAIL = "YOUR_EMAIL_ADDRESS@gmail.com";
    // NOTE: For Gmail, use an App Password, NOT your main password.
    private static final String SENDER_PASSWORD = "YOUR_APP_PASSWORD"; 
    // ...
    ```

3.  Ensure your mail server settings (SMTP host/port) are correct within the `SendOtpServlet.java`. The default settings for Gmail are provided.

### Installation

1.  **Clone or download** this repository.
2.  **Import** the project into an IDE (e.g., Eclipse/IntelliJ) as a Dynamic Web Project.
3.  **Resolve Dependencies:** The necessary JAR files (Jakarta Mail, Activation API) are typically included in `src/main/webapp/WEB-INF/lib`. Ensure these are added to your project's build path.
4.  **Deploy:** Export the project as a WAR file or deploy the project context directly to your configured Tomcat server.

---

## 🚀 Usage

1.  Start your Tomcat server.
2.  Open your browser and navigate to the application's root URL: `http://localhost:8080/your-app-name/index.html`
3.  Enter the email address you wish to verify on the home page.
4.  Check the inbox of the entered email for the 6-digit OTP.
5.  Enter the received OTP on the verification page (`verify.html`).
6.  Successful verification redirects you to `success.html`.

---

## 👤 Author

**Shivansh Mishra**
* GitHub: [@shivanshmishra54](https://github.com/shivanshmishra54)
* LinkedIn: [shivansh-mishra54](https://www.linkedin.com/in/shivansh-mishra54/)


---

## 📄 License

This project is licensed under the **MIT License**.

Feel free to use, modify, and distribute this code for personal or educational purposes. See the `LICENSE` file for full details.
