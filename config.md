✅ Recommended Format

Here’s the standard structure you should use for each environment variable:

| Variable    | Description                                     | Default Value |  Example     |
| ----------- | ----------------------------------------------- | ------------- |  ----------- |
| `VARIABLE_NAME` | What it does and where it’s used in the application. | (If applicable) |  `example_value` |


| Variable            | Description                                                                                                     | Default Value |  Example            |
|---------------------|-----------------------------------------------------------------------------------------------------------------| ------------- |  ------------------ |
| `DATABASE_URL`      | The JDBC connection string for the PostgreSQL database. Used by Spring Boot to establish database connectivity. | None          | `jdbc:postgresql://localhost:5432/MY_APP_DB` |
| `DATABASE_USERNAME` | Username for connecting to the PostgreSQL database.                                                             | None          |  `postgres`         |
| `DATABASE_PASSWORD` | Password for the specified PostgreSQL user.                                                                     | None          | `mysecretpassword` |
| `DDL`               | Controls how Hibernate handles schema generation (e.g., create, update, validate, none).                        | `update`      | `update`           |
| `PORT`           | The port number on which the Spring Boot application runs. If not specified, defaults to `8080`.                | `8768`            | `8080`     |
| `API_VERSIONING` | Defines the base version of the API for version control in endpoints                                            | None              |`/api/v1`, `/api/v2`       |


🛡️ Keycloak Configuration & OAuth2 Security

| Variable             | Description                                                                                                | Default Value | Required | Example                            |
| -------------------- | ---------------------------------------------------------------------------------------------------------- | ------------- | -------- | ---------------------------------- |
| `KEYCLOAK_SERVER`    | The base URL of the Keycloak authentication server used for user login and token validation.               | None          |`http://localhost:8090`         |
| `KEYCLOAK_USERNAME`  | The admin or service account username used to authenticate with Keycloak for administrative or API operations. | None          |`admin`                         |
| `KEYCLOAK_PASSWORD`  | The password for the Keycloak admin or service account user.                                               | None          |`admin123`                      |
| `KEYCLOAK_REALM`     | The Keycloak realm name that the application belongs to. Defines the security domain for users and clients. | None          |`nkwadoma-realm`                |
| `KEYCLOAK_CLIENT_ID` | The client ID registered in Keycloak that represents this Spring Boot application.                         | None          |`nkwadoma-api`                  |
| `KEYCLOAK_CLIENT_SECRET` | The secret associated with the Keycloak client (used for confidential clients).                            | None          | `e4a12b1f-89a4-4eab-93f9-7d08d8a5d3c2` |
| `PREFERRED_USERNAME` | Specifies the Keycloak user attribute to treat as the principal username in authentication.                   | `preferred_username` | `email`                            |


🧩 Prembly Integration

| Variable           | Description                                                                                                                                      | Default Value                                       | Example                                                |
| ------------------ |--------------------------------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------|--------------------------------------------------------|
| `PREMBLY_BASE_URL` | Base API endpoint for Prembly’s IdentityPass verification services.                                                                              | `https://api.prembly.com/identitypass/verification` | `https://api.prembly.com/identitypass/verification`    |
| `PREMBLY_LIVE_APP_ID` | The application ID used for authenticating requests to the Prembly API.                                                                          | None                                                | `H3je1ce3-838j-ex9M-a744-0c28a50393r4`                 |
| `PREMBLY_LIVE_APP_KEY` | The secret key used to securely authenticate with the Prembly API. For production use live credentisal but for test environment use sand box key | `None                                               | `live_sk_R3alAPIKe.....` `sandbox_sk_RXvP6AphGtLKa...` |

📧 Email Configuration

| Variable     | Description                                                    | Default Value | Example            |
| ------------ | -------------------------------------------------------------- | ------------- | ------------------ |
| `EMAIL_HOST` | SMTP mail server host address used for sending emails.         | None          | `smtp.gmail.com`   |
| `EMAIL_PORT` | Port number for the SMTP mail server.                          | None          | `587`              |
| `EMAIL_USERNAME` | Username or email address for SMTP authentication.             | None          | `noreply@nkwadoma.com` |
| `EMAIL_PASSWORD` | Password or app-specific key for the SMTP email account.       | None          | `your-email-password` |
| `EMAIL_SENDER` | The display email address used in the “From” field of sent emails. | None          | `support@nkwadoma.com` |

🏦 Credit Registry Integration

| Variable                     | Description                                                               | Default Value | Example                             |
| ---------------------------- |---------------------------------------------------------------------------| --------- |-------------------------------------|
| `CREDIT_REGISTRY_EMAIL_ADDRESS` | Registered email address for authenticating with the Credit Registry API. | None      | `apiuser@creditregistry.com`        |
| `CREDIT_REGISTRY_SUBSCRIBERID` | Unique subscriber ID assigned by Credit Registry for API access.          | None      | `SUB-123456-ID`                     |
| `CREDIT_REGISTRY_AGENT_PASSWORD` | Authentication password for Credit Registry API access.                   | None      | `CR@g49tPass123`                    |
| `CREDIT_REGISTRY_URL`        | Base URL for Credit Registry API endpoints.                               | None      | `https://api.creditregistry.com/v2` |
| `TEST_BVN_VALUE`             | Sample BVN used for sandbox integration testing only.                     | 22200085865          | `12345678901`                       |

🔐 JWT & Encryption

| Variable     | Description                                                                | Default Value | Example            |
| ------------ | -------------------------------------------------------------------------- | ------------- | ------------------ |
| `JWT_SECRET` | Secret key used to sign and verify JWT tokens.                             | None          | `super-secret-jwt-key` |
| `JWT_EXPIRATION` | Token expiration time in milliseconds or seconds (depending on configuration). | None          | `3600000`          |
| `IV_AES_KEY` | Initialization vector used for AES encryption/decryption.                  | None          | `a1b2c3d4e5f6g7h8` |
| `AES_SECRET_KEY` | Secret key for AES encryption used in securing sensitive data.             | None          | `0123456789abcdef` |


👑 Super Admin Configuration

| Variable             | Description                                                              | Default Value | Example          |
| -------------------- | ------------------------------------------------------------------------ | ------------- | ---------------- |
| `SUPER_ADMIN_FIRST_NAME` | First name of the default super admin created during application setup.  | None          | `Ned`            |
| `SUPER_ADMIN_LAST_NAME` | Last name of the default super admin created during application setup.   | None          | `Stark`          |
| `SUPER_ADMIN_EMAIL`  | Email address of the default super admin for login and system notifications. | None          | `admin@nkwadoma.com` |
