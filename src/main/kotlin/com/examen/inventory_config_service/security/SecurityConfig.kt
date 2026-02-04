package com.examen.inventory_config_service.security

import org.springframework.context.annotation.Bean
import org.springframework.http.HttpMethod
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.annotation.web.configurers.oauth2.server.resource.OAuth2ResourceServerConfigurer
import org.springframework.security.web.SecurityFilterChain

@EnableWebSecurity
class SecurityConfig {
    @Bean
    fun filterChain(http: HttpSecurity): SecurityFilterChain {
        http
            .authorizeHttpRequests {
                it.requestMatchers("/public/**").permitAll()
                it.requestMatchers("/api/rules/**").authenticated()
                it.requestMatchers(HttpMethod.POST, "/api/rules/**").hasRole("ADMIN")
                it.requestMatchers(HttpMethod.PUT, "/api/rules/**").hasRole("ADMIN")
                it.requestMatchers(HttpMethod.PATCH, "/api/rules/**").hasRole("ADMIN")
            }
            .oauth2ResourceServer { it.jwt() }
        return http.build()
    }
}

private fun OAuth2ResourceServerConfigurer<HttpSecurity>.jwt() {
    TODO("Not yet implemented")
}
