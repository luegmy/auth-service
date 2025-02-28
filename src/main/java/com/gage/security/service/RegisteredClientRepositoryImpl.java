package com.gage.security.service;

import com.gage.security.persistence.entity.OAuthClientEntity;
import com.gage.security.persistence.repository.OAuthClientRepository;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;


@Service
@AllArgsConstructor
@Primary
public class RegisteredClientRepositoryImpl implements RegisteredClientRepository {

    private OAuthClientRepository clientRepository;

    @Override
    public void save(RegisteredClient registeredClient) {
        OAuthClientEntity entity = new OAuthClientEntity();
        entity.setId(registeredClient.getId());
        entity.setClientId(registeredClient.getClientId());
        entity.setClientSecret(registeredClient.getClientSecret());
        entity.setClientAuthenticationMethod(registeredClient.getClientAuthenticationMethods().stream()
                .map(ClientAuthenticationMethod::getValue)
                .collect(Collectors.joining()));
        entity.setGrantTypes(registeredClient.getAuthorizationGrantTypes().stream()
                .map(AuthorizationGrantType::getValue).toList());
        entity.setRedirectUris(registeredClient.getRedirectUris().stream().toList());
        entity.setPostLogoutRedirectUri(registeredClient.getPostLogoutRedirectUris().stream().toList());
        entity.setScopes(registeredClient.getScopes().stream().toList());
        clientRepository.save(entity);
    }

    @Override
    public RegisteredClient findById(String id) {
        return clientRepository.findById(id).map(this::mapToRegisteredClient).orElse(null);
    }

    @Override
    public RegisteredClient findByClientId(String clientId) {
        return clientRepository.findById(clientId).map(this::mapToRegisteredClient).orElse(null);
    }

    private RegisteredClient mapToRegisteredClient(OAuthClientEntity entity) {
        RegisteredClient.Builder builder = RegisteredClient.withId(entity.getId())
                .clientId(entity.getClientId())
                .clientSecret(entity.getClientSecret())
                .clientAuthenticationMethod(new ClientAuthenticationMethod(entity.getClientAuthenticationMethod()));
        entity.getGrantTypes().forEach(s -> builder.authorizationGrantType(new AuthorizationGrantType(s)));
        entity.getRedirectUris().forEach(builder::redirectUri);
        entity.getPostLogoutRedirectUri().forEach(builder::postLogoutRedirectUri);
        entity.getScopes().forEach(builder::scope);
        return builder.build();

    }
}
