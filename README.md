# Request Monitoring System | Desktop application

A Java Swing application for tracking service requests at San Beda University. The system records request status and timestamped review notes.

**Tools** · Java 22 · Swing · MySQL · JDBC · Maven

## How it works

Department staff submit and update requests. General Services staff review requests, add notes and approve or reject them. The head of General Services makes the final decision on approved requests.

## Local setup

Open the folder containing `pom.xml` in NetBeans as a Maven project. Use JDK 22 and a local MySQL server. Maven downloads MySQL Connector/J and JCalendar.

1. Create an empty database named `request_monitoring_db` and import [database/schema.sql](database/schema.sql) into it. This schema was reconstructed from the Java queries. It contains no original user or request records.
2. Set `RMS_DB_USER` and `RMS_DB_PASSWORD` in the environment that launches NetBeans, then restart the IDE. The default `RMS_DB_URL` is `jdbc:mysql://localhost:3306/request_monitoring_db`. Keep local credentials out of the repository.
3. Create demo accounts in the selected database. In a private SQL session, set `@demo_password` to a fresh, nonempty test-only ASCII string before running the following statements. The three sample users share that local test password.

```sql
INSERT INTO users (username, password, name, role)
VALUES
  ('department', SHA2(@demo_password, 256), 'Demo Department', 'DEPARTMENT_STAFF'),
  ('services', SHA2(@demo_password, 256), 'Demo Services', 'GENSERV_STAFF'),
  ('head', SHA2(@demo_password, 256), 'Demo Head', 'HEAD_STAFF');
SET @demo_password = NULL;
```

4. Run the project in NetBeans, or run `mvn compile exec:java` from the project root. Sign in as `department` to submit a sample request. Review it as `services`, then open Final Approval as `head`.

This is a local portfolio demo. Use fictional records and test credentials only. The original login implementation uses SHA-256 for password verification. The original logo file was outside the project, so the forms omit it. The screenshots below show the original interface.

## Project preview

[![Request Monitoring System application preview](https://bongalosjeru.github.io/screenshots/request-monitoring-1.png)](https://bongalosjeru.github.io/screenshots/request-monitoring-1.png)

[Screen 1](https://bongalosjeru.github.io/screenshots/request-monitoring-1.png) · [Screen 2](https://bongalosjeru.github.io/screenshots/request-monitoring-2.png) · [Screen 3](https://bongalosjeru.github.io/screenshots/request-monitoring-3.png) · [Screen 4](https://bongalosjeru.github.io/screenshots/request-monitoring-4.png) · [Screen 5](https://bongalosjeru.github.io/screenshots/request-monitoring-5.png) · [Screen 6](https://bongalosjeru.github.io/screenshots/request-monitoring-6.png) · [Screen 7](https://bongalosjeru.github.io/screenshots/request-monitoring-7.png)

[Jeru Bongalos’s portfolio](https://bongalosjeru.github.io/)
