# Mail Sending App

A small Spring Boot REST API that sends emails through Gmail's SMTP server.

## Tech stack

- Java 21
- Spring Boot 3.4 (Web, Mail, Data JPA)
- MySQL
- Maven (the wrapper is included)

## Before you start

You need:

- JDK 21
- A MySQL server with an empty database. No tables are used yet, but the app connects to it when it starts:

  ```sql
  CREATE DATABASE empdb;
  ```

- A Gmail account with 2-Step Verification turned on, and an
  [app password](https://myaccount.google.com/apppasswords) for it. Your normal Gmail password will
  not work.

## Configuration

`application.properties` holds only placeholders. Set the real values as environment variables:

| Variable | What it is | Default |
| --- | --- | --- |
| `MAIL_USERNAME` | The Gmail address that sends the emails | `your-email@gmail.com` (placeholder) |
| `MAIL_PASSWORD` | The Gmail app password | `your-gmail-app-password` (placeholder) |
| `DB_URL` | JDBC address of the database | `jdbc:mysql://localhost:3306/empdb` |
| `DB_USERNAME` | MySQL user | `root` |
| `DB_PASSWORD` | MySQL password | `your-mysql-password` (placeholder) |

Never commit real passwords to this repository.

## Run it

```bash
git clone https://github.com/surajpawar-dev/MailSendingAPP.git
cd MailSendingAPP/mailSending
```

macOS or Linux:

```bash
export MAIL_USERNAME="you@gmail.com"
export MAIL_PASSWORD="your app password"
export DB_PASSWORD="your mysql password"
sh mvnw spring-boot:run
```

Windows (PowerShell):

```powershell
$env:MAIL_USERNAME = "you@gmail.com"
$env:MAIL_PASSWORD = "your app password"
$env:DB_PASSWORD = "your mysql password"
.\mvnw.cmd spring-boot:run
```

The app starts on `http://localhost:8080`.

## API

### Send an email

`POST /simpleMail`

```bash
curl -X POST http://localhost:8080/simpleMail \
  -H "Content-Type: application/json" \
  -d '{"to": "recipient@example.com", "subject": "Hello", "body": "Sent from Spring Boot"}'
```

| Field | Meaning |
| --- | --- |
| `to` | Recipient's email address |
| `subject` | Subject line |
| `body` | Plain text message |

The reply is plain text: `Message Sent Successfully...`, or `Error sending message: ...` with the
reason. Both come back with status 200.

`EmailService` also has a method that sends an email with an attachment. No endpoint uses it yet.

## Tests

```bash
sh mvnw test
```

The tests use a fake mail sender, so they need no Gmail account or database and send no real emails.

## Known limits

- The endpoint has no login, so anyone who can reach the app can send email from your account. Run
  it on your own machine only.
- The request fields are not validated.
