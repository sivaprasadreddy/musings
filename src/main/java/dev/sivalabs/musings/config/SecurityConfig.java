package dev.sivalabs.musings.config;

import dev.sivalabs.musings.users.Role;
import dev.sivalabs.musings.users.SecurityUser;
import io.github.wimdeblauwe.shadleaf.security.CurrentUserResolver;
import io.github.wimdeblauwe.shadleaf.security.DefaultCurrentUserResolver;
import io.github.wimdeblauwe.shadleaf.security.ShadleafUser;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.access.hierarchicalroles.RoleHierarchy;
import org.springframework.security.access.hierarchicalroles.RoleHierarchyImpl;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
class SecurityConfig {

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    AuthenticationManager authenticationManager(UserDetailsService uds, PasswordEncoder pe) {
        var authProvider = new DaoAuthenticationProvider(uds);
        authProvider.setPasswordEncoder(pe);
        return new ProviderManager(authProvider);
    }

    @Bean
    RoleHierarchy roleHierarchy() {
        return RoleHierarchyImpl.fromHierarchy("%s > %s".formatted(Role.ROLE_ADMIN.name(), Role.ROLE_USER.name()));
    }

    @Bean
    CurrentUserResolver currentUserResolver() {
        CurrentUserResolver fallback = new DefaultCurrentUserResolver();
        return authentication -> authentication.getPrincipal() instanceof SecurityUser user
                ? ShadleafUser.of(user.getName(), user.getUsername(), user.getUsername(), null)
                : fallback.resolve(authentication);
    }
}
