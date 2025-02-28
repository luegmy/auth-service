package com.gage.security.persistence.entity;

import com.gage.security.util.StringListConverter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity(name = "Oauth_client")
public class OAuthClientEntity {

    @Column(nullable = false)
    private String id;

    @Id
    @Column(nullable = false,name = "client_id")
    private String clientId;

    @Column(nullable = false,name = "client_secret")
    private String clientSecret;

    @Column(nullable = false,name = "client_authentication_method")
    private String clientAuthenticationMethod;

    @Column(nullable = false, name = "grant_types")
    @Convert(converter = StringListConverter.class)
    private List<String> grantTypes;

    @Column(nullable = false, name = "redirect_uris")
    @Convert(converter = StringListConverter.class)
    private List<String> redirectUris;

    @Column(nullable = false, name = "post_logout_redirect_uri")
    @Convert(converter = StringListConverter.class)
    private List<String> postLogoutRedirectUri;

    @Column(nullable = false)
    @Convert(converter = StringListConverter.class)
    private List<String> scopes;
}
