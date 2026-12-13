# Customer Feedback System (Java + MySQL)

A public customer feedback portal with a private administrator dashboard.

## Stack
- Java 17, Jakarta Servlet 6 / JSP
- Apache Tomcat 10.1
- MySQL 8+
- Maven WAR build
- BCrypt password hashing

## Local setup
1. Install JDK 17, Maven, MySQL 8, and Tomcat 10.1.
2. Create database: `CREATE DATABASE customer_feedback;`
3. Set environment variables:
   - `DB_USER` (e.g. root)
   - `DB_PASSWORD` (your MySQL password)
   - Optional `DATABASE_URL` (JDBC URL, e.g. `jdbc:mysql://localhost:3306/customer_feedback?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC`)
4. Run `mvn clean package`.
5. Copy `target/ROOT.war` into Tomcat's `webapps` folder and start Tomcat.
6. Open `http://localhost:8080/` for the customer form.

## Create the first admin securely
Before opening the site publicly, set `ADMIN_SETUP_KEY` in the server environment to a random secret of at least 24 characters. Do not commit it to Git or share it with customers.
Open `/admin/setup` once. Enter the setup key, username `admin`, and a strong unique password (at least 12 characters). The password is stored as a BCrypt hash. After the first admin is created, the setup endpoint returns 404 and cannot create another admin.
Then sign in at `/admin/login.jsp`.

## Deployment
Deploy the WAR to a Java/Tomcat host and provision a MySQL database. Configure `DB_USER`, `DB_PASSWORD`, and `DATABASE_URL` in the host's secret/environment settings. Also configure `ADMIN_SETUP_KEY` before first boot. Use HTTPS. After creating the first admin, remove `ADMIN_SETUP_KEY` from the host environment. The app's database tables are created automatically on startup.

Important: the public feedback URL is the site root `/`; share that URL with customers. Admin URL is `/admin/login.jsp`. The setup URL `/admin/setup` is only for initial provisioning and should not be shared.

## Security notes
- Admin passwords use BCrypt hashes.
- SQL uses prepared statements.
- Admin pages require a server-side session.
- Feedback text is escaped before rendering in the admin table.
- Use HTTPS and strong database credentials in production.
- For a production deployment, add CSRF protection, rate limiting/CAPTCHA, email verification, and audit logging before collecting sensitive or high-volume feedback.
