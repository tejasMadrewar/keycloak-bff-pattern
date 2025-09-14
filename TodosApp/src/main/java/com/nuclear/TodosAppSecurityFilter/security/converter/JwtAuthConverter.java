package com.nuclear.TodosAppSecurityFilter.security.converter;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimNames;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class JwtAuthConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    final JwtAuthenticationConverter defaultConverter = new JwtAuthenticationConverter();

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {
        Collection<GrantedAuthority> authorities = extractResourceRoles(jwt);
        return new JwtAuthenticationToken(jwt, authorities, getPrincipalClaim(jwt));

    }

    private Collection<GrantedAuthority> extractResourceRoles(Jwt jwt) {
        // scope
        Collection<GrantedAuthority> authorities = defaultConverter.convert(jwt).getAuthorities();
        // roles
        List<String> realmRoles = jwt.getClaimAsMap("realm_access") != null
                //? (List<String>) ((Map<String, Object>) jwt.getClaimAsMap("realm_access")).get("roles")
                ? (List<String>) (jwt.getClaimAsMap("realm_access")).get("roles")
                : List.of();
        List<GrantedAuthority> realmAuthorities = realmRoles.stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                .collect(Collectors.toList());
        realmAuthorities.addAll(authorities);
        return realmAuthorities;
    }

    private String getPrincipalClaim(Jwt jwt) {
        String claimName = JwtClaimNames.SUB;
        claimName = "preferred_username";
        return jwt.getClaim(claimName);
    }
}
