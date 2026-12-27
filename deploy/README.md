# Portfolio demo deployment

This branch is explicitly a synthetic demonstration, not the real production service.
It uses Java 17, Maven, Tomcat 10.1, MySQL and exposed container HTTP port 8080.
Use a private MySQL network and a separate `hardware_demo` database. Initialize it
using the database administrator with `deploy/schema.sql`, then configure a
least-privilege account for the app with only SELECT and INSERT on that database.
Database credentials must be stored as service environment variables:
`SPRING_DATASOURCE_URL` (JDBC MySQL URL), `SPRING_DATASOURCE_USERNAME`, and
`SPRING_DATASOURCE_PASSWORD`. For external network databases, require encrypted
TLS according to the provider. No SMTP service is used or configured.

Run `docker build -t hardware-demo .` and map container port 8080. In Railway,
use the Dockerfile and route the public HTTPS endpoint to port 8080. The homepage
is `/`. Cookies are HTTPS-only. Use HTTPS rather than disabling secure cookies.

The homepage provides the intentionally public synthetic demo login credentials:
* Customer: demo.user@example.invalid / Demo User / DemoUser!2027
* Engineer: demo.admin@example.invalid / Demo Engineer / DemoAdmin!2027

Only fictional data belongs in the demo. Outgoing email, registration, password
reset and account changes are disabled. Login verifies PBKDF2 hashes; role and
CSRF checks are enforced on routes, and demo writes are limited. Free text is not persisted: submitted descriptions and contact messages are replaced with synthetic text. The admin role
can browse fictional records, not send emails or change passwords. This is not
production-grade security. Avoid collecting personal information and do not
connect a live database.

Historical repository commits can still contain formerly hard-coded local/mail
credentials. Rotate those credentials independently; this demo branch does not
reuse them or compile historical generated artifacts.
