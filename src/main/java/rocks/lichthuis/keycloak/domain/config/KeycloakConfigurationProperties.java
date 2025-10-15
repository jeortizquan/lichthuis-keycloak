package rocks.lichthuis.keycloak.domain.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(
    prefix = "keycloak"
)
public record KeycloakConfigurationProperties(String authServerUrl, String clientId, String clientSecret, String realm) {
}
