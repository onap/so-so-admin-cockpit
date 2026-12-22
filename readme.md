# ONAP SO Admin Cockpit

----
----

# Introduction

The SO Admin Cockpit component allows a user to have a detailed monitoring view of the 
Camunda BPMN workflows in SO.

# Compiling SO Admin Cockpit

SO Admin Cockpit Adapter can be compiled with `mvn clean install`

# Runtime configuration

The container loads additional Spring configuration from `/app/config/override.yaml`
by default. Set `CONFIG_PATH` to use a different location. Use deployment-managed
configuration for the authentication properties below.

- `spring.security.usercredentials` supplies each GUI user's `username`,
  `password`, and `role` when using the `basic` profile. Prefer a BCrypt hash
  for the password.
- `camunda.rest.api.auth` and `mso.database.rest.api.auth` hold the full
  Authorization header values for Camunda and RequestDB.
- `so.auth.username` and `so.auth.password` supply the CatalogDB credentials.

To serve HTTPS directly from the Cockpit, mount the server keystore from a
deployment secret and configure `server.ssl.enabled`, `server.ssl.key-store`,
`server.ssl.key-store-type`, and `server.ssl.key-store-password` at runtime.
Supply `server.ssl.key-password` if the key has a separate password.

# Getting Help

Subscribe and post messages with SO tag in onap-discuss group at https://lists.onap.org/g/onap-discuss

