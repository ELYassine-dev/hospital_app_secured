package com.patient.hospital_patients.security;

import com.patient.hospital_patients.security.service.LoadUser;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
@EnableWebSecurity
@AllArgsConstructor
public class SecurityConfig {
private PasswordEncoder passwordencoder;
private LoadUser userdetailsimp;

//@Bean
  JdbcUserDetailsManager jdbcUserDetailsManager(DataSource dataSource) {
      return new JdbcUserDetailsManager(dataSource);
}

//@Bean
    InMemoryUserDetailsManager inMemoryUserDetailsManager(){
        return new InMemoryUserDetailsManager(
                User.withUsername("user1").password(passwordencoder.encode("123")).roles("USER").build(),
                User.withUsername("user2").password(passwordencoder.encode("123")).roles("USER").build(),
                User.withUsername("admin").password(passwordencoder.encode("123")).roles("ADMIN","USER").build()
        );
    }



    @Bean
    public SecurityFilterChain securityfilterchain(HttpSecurity http) throws Exception {

        http.formLogin(log->log
                .loginPage("/login")
                .defaultSuccessUrl("/user/index",true)
                .permitAll());
        http.authorizeHttpRequests(auth->auth
                .requestMatchers("/webjars/**").permitAll()
                .requestMatchers("/user/**").hasRole("USER")
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .anyRequest()
                .authenticated())
                .userDetailsService(userdetailsimp)
                .exceptionHandling(e->e
                        .accessDeniedPage("/403"));



        return http.build();
    }
}
