package org.example.sambank.Config;

import lombok.RequiredArgsConstructor;
import org.example.sambank.Service.OurUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration //make bean configuration on all server
@EnableWebSecurity //this web server is rounded with security
@RequiredArgsConstructor
public class SecurityConfig {

    private final OurUserDetailsService ourUserDetailsService;

    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider(){
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
        daoAuthenticationProvider.setUserDetailsService(ourUserDetailsService); // help me to change user log in name
        daoAuthenticationProvider.setPasswordEncoder(new BCryptPasswordEncoder()); // 8
        return daoAuthenticationProvider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http.csrf().disable()
                .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                .and()
                .authenticationProvider(daoAuthenticationProvider())
                .authorizeHttpRequests()
                .requestMatchers("/api/v1/auth/register/employee", "/api/v1/auth/register/customer").permitAll()
                .requestMatchers("/api/v1/auth/admin/**", "/api/v1/account/active/**", "/api/v1/account/block/**").hasAuthority("ADMIN")
                .requestMatchers("/api/v1/employee/**").hasAuthority("EMPLOYEE")
                .requestMatchers("/api/v1/customer/**", "/api/v1/account/deposit/**", "/api/v1/account/create", "/api/v1/account/withdraw/**", "/api/v1/account/transfer/**").hasAuthority("CUSTOMER")
                .anyRequest().authenticated()
                .and()
                .logout().logoutUrl("/api/v1/auth/logout")
                .deleteCookies("JSESSIONID")
                .invalidateHttpSession(true)
                .and()
                .httpBasic();
        return http.build();
    }
}
