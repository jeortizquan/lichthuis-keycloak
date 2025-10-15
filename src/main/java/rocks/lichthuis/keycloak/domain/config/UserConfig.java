package rocks.lichthuis.keycloak.domain.config;

import org.keycloak.OAuth2Constants;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import rocks.lichthuis.keycloak.domain.service.UserService;

@Configuration
@EnableConfigurationProperties({KeycloakConfigurationProperties.class})
public class UserConfig {
  @Bean
  public UserService userService(Keycloak keycloak, String realm) {
    return new UserService(keycloak, realm);
  }

  @Bean
  public Keycloak getKeycloak(KeycloakConfigurationProperties keycloakConfigurationProperties) {
    return KeycloakBuilder.builder()
                          .serverUrl(keycloakConfigurationProperties.authServerUrl())
                          .realm(keycloakConfigurationProperties.realm())
                          .clientId(keycloakConfigurationProperties.clientId())
                          .clientSecret(keycloakConfigurationProperties.clientSecret())
                          .grantType(OAuth2Constants.CLIENT_CREDENTIALS)
                          .build();
  }

  @Bean
  public String getRealm(KeycloakConfigurationProperties keycloakConfigurationProperties) {
    return keycloakConfigurationProperties.realm();
  }
}
