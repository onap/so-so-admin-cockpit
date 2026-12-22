/*
 * Copyright (C) 2026 Deutsche Telekom AG. All rights reserved.
 * SPDX-License-Identifier: Apache-2.0
 */
package org.onap.so.monitoring.rest.api;

import static org.junit.jupiter.api.Assertions.assertFalse;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.onap.so.security.UserCredentials;
import org.springframework.boot.context.properties.bind.Bindable;
import org.springframework.boot.context.properties.bind.Binder;
import org.springframework.boot.context.properties.source.ConfigurationPropertySources;
import org.springframework.boot.env.YamlPropertySourceLoader;
import org.springframework.core.io.ClassPathResource;

class RuntimeCredentialDefaultsTest {

    @Test
    void productionConfigHasNoCredentialDefaults() throws IOException {
        var sources = new YamlPropertySourceLoader().load("production", new ClassPathResource("application.yaml"));
        var config = new Binder(ConfigurationPropertySources.from(sources));

        for (String property : List.of("camunda.rest.api.auth", "mso.database.rest.api.auth", "mso.db.auth",
                "so.auth.username", "so.auth.password", "spring.security.user.name", "spring.security.user.password",
                "server.ssl.key-store", "server.ssl.key-store-password", "server.ssl.key-password",
                "server.ssl.trust-store", "server.ssl.trust-store-password")) {
            assertFalse(config.bind(property, String.class).isBound(), property);
        }
        assertFalse(config.bind("spring.security.usercredentials", Bindable.listOf(UserCredentials.class)).isBound(),
                "spring.security.usercredentials");
    }

    @Test
    void productionStoresAreAbsentFromClasspath() {
        assertFalse(new ClassPathResource("org.onap.so.p12").exists());
        assertFalse(new ClassPathResource("org.onap.so.trust.jks").exists());
    }
}
